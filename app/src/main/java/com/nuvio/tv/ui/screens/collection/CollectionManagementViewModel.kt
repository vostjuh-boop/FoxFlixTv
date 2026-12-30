package com.nuvio.tv.ui.screens.collection

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nuvio.tv.R
import com.nuvio.tv.core.sync.CollectionSyncService
import com.nuvio.tv.data.local.CollectionsDataStore
import com.nuvio.tv.data.local.ValidationResult
import com.nuvio.tv.domain.model.Collection
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

private const val MAX_COLLECTION_IMPORT_BYTES = 2 * 1024 * 1024

enum class ImportMode { PASTE, FILE, URL }

data class CollectionManagementUiState(
    val collections: List<Collection> = emptyList(),
    val isLoading: Boolean = true,
    val showImportDialog: Boolean = false,
    val importText: String = "",
    val importError: String? = null,
    val exportedJson: String? = null,
    val importMode: ImportMode = ImportMode.FILE,
    val importUrl: String = "",
    val validationResult: ValidationResult? = null,
    val validatedJson: String? = null,
    val isLoadingImport: Boolean = false,
    val importSummary: CollectionImportSummary? = null,
    val error: String? = null,
    val movingCollectionKey: String? = null
)

@HiltViewModel
class CollectionManagementViewModel @Inject constructor(
    private val collectionsDataStore: CollectionsDataStore,
    private val collectionSyncService: CollectionSyncService,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(CollectionManagementUiState())
    val uiState: StateFlow<CollectionManagementUiState> = _uiState.asStateFlow()

    private var collectionMoveBaseline: List<Collection>? = null
    private var collectionDraftOrder: List<String>? = null
    private var pendingCollectionOrder: List<String>? = null
    private var collectionPersistGeneration: Int = 0

    init {
        viewModelScope.launch {
            collectionsDataStore.collections.collectLatest { collections ->
                val resolved = resolveObservedCollections(collections)
                _uiState.update {
                    it.copy(collections = resolved, isLoading = false)
                }
            }
        }
    }

    fun deleteCollection(collectionId: String) {
        pendingCollectionOrder = null
        viewModelScope.launch {
            collectionsDataStore.removeCollection(collectionId)
            collectionSyncService.triggerPush()
        }
    }

    fun enterCollectionMoveMode(collectionId: String) {
        val current = _uiState.value.collections
        if (current.size <= 1 || current.none { it.id == collectionId }) return
        pendingCollectionOrder = null
        collectionMoveBaseline = current
        collectionDraftOrder = current.map { it.id }
        _uiState.update { it.copy(movingCollectionKey = collectionId) }
    }

    fun moveCollectionDuringDrag(collectionId: String, direction: Int): Int? {
        val draft = collectionDraftOrder ?: return null
        val fromIndex = draft.indexOf(collectionId)
        val toIndex = fromIndex + direction
        if (fromIndex < 0 || toIndex !in draft.indices) return null
        val reordered = draft.toMutableList().apply {
            add(toIndex, removeAt(fromIndex))
        }
        collectionDraftOrder = reordered
        applyCollectionDraftOrder()
        return toIndex
    }

    fun confirmCollectionMove() {
        val draft = collectionDraftOrder
        val baseline = collectionMoveBaseline
        val baselineIds = baseline?.map { it.id }
        collectionDraftOrder = null
        collectionMoveBaseline = null
        _uiState.update { it.copy(movingCollectionKey = null) }
        if (draft == null || draft == baselineIds) return

        val ordered = orderCollectionsByIds(_uiState.value.collections, draft)
        val orderedIds = ordered.map { it.id }
        val generation = ++collectionPersistGeneration
        pendingCollectionOrder = orderedIds
        viewModelScope.launch {
            var wrote = false
            try {
                withContext(NonCancellable) {
                    collectionsDataStore.setCollections(ordered)
                    wrote = true
                    collectionSyncService.triggerPush()
                }
            } catch (ce: CancellationException) {
                throw ce
            } catch (_: Throwable) {
                wrote = false
            }
            if (!wrote && generation == collectionPersistGeneration) {
                if (pendingCollectionOrder == orderedIds) {
                    pendingCollectionOrder = null
                }
                if (baseline != null && _uiState.value.movingCollectionKey == null) {
                    _uiState.update { it.copy(collections = orderCollectionsByIds(it.collections, baseline.map { c -> c.id })) }
                }
            }
        }
        viewModelScope.launch {
            delay(2_500L)
            if (generation == collectionPersistGeneration && pendingCollectionOrder == orderedIds) {
                pendingCollectionOrder = null
            }
        }
    }

    fun cancelCollectionMove() {
        val baseline = collectionMoveBaseline
        collectionDraftOrder = null
        collectionMoveBaseline = null
        pendingCollectionOrder = null
        _uiState.update {
            it.copy(
                movingCollectionKey = null,
                // Old order, current contents: a collection edited elsewhere while the row was carried keeps its edit.
                collections = baseline?.let { old -> orderCollectionsByIds(it.collections, old.map { c -> c.id }) }
                    ?: it.collections
            )
        }
    }

    private fun applyCollectionDraftOrder() {
        val draft = collectionDraftOrder ?: return
        _uiState.update { state ->
            state.copy(collections = orderCollectionsByIds(state.collections, draft))
        }
    }

    private fun resolveObservedCollections(collections: List<Collection>): List<Collection> {
        val draft = collectionDraftOrder
        if (draft != null) return orderCollectionsByIds(collections, draft)
        val pending = pendingCollectionOrder
        if (pending != null) {
            val emittedIds = collections.map { it.id }
            if (emittedIds == pending || emittedIds.toSet() != pending.toSet()) {
                pendingCollectionOrder = null
                return collections
            }
            return orderCollectionsByIds(collections, pending)
        }
        return collections
    }

    private fun orderCollectionsByIds(
        collections: List<Collection>,
        orderIds: List<String>
    ): List<Collection> {
        val byId = collections.associateBy { it.id }
        val seen = LinkedHashSet<String>()
        val ordered = ArrayList<Collection>(collections.size)
        for (id in orderIds) {
            val collection = byId[id] ?: continue
            if (seen.add(id)) ordered.add(collection)
        }
        for (collection in collections) {
            if (seen.add(collection.id)) ordered.add(collection)
        }
        return ordered
    }

    fun exportCollections(): String {
        val json = collectionsDataStore.exportToJson(_uiState.value.collections)
        _uiState.update { it.copy(exportedJson = json) }
        return json
    }

    fun clearExported() {
        _uiState.update { it.copy(exportedJson = null) }
    }

    fun showImportDialog() {
        _uiState.update {
            it.copy(
                showImportDialog = true, importText = "", importError = null,
                importMode = ImportMode.FILE, importUrl = "",
                validationResult = null, validatedJson = null, isLoadingImport = false,
                importSummary = null
            )
        }
    }

    fun hideImportDialog() {
        _uiState.update {
            it.copy(
                showImportDialog = false, importText = "", importError = null,
                importMode = ImportMode.FILE, importUrl = "",
                validationResult = null, validatedJson = null, isLoadingImport = false
            )
        }
    }

    fun updateImportText(text: String) {
        _uiState.update { it.copy(importText = text, importError = null) }
    }

    fun importCollections() {
        val json = _uiState.value.importText.trim()
        if (json.isBlank()) {
            _uiState.update { it.copy(importError = context.getString(R.string.collections_import_paste_json_required)) }
            return
        }
        persistImportedCollections(json)
    }

    private fun persistImportedCollections(json: String) {
        val validation = collectionsDataStore.validateCollectionsJson(json)
        if (!validation.valid) {
            _uiState.update { it.copy(importError = validation.error ?: context.getString(R.string.collections_import_invalid_or_empty)) }
            return
        }
        val imported = collectionsDataStore.importFromJson(json)
        if (imported.isEmpty()) {
            _uiState.update { it.copy(importError = context.getString(R.string.collections_import_invalid_or_empty)) }
            return
        }
        val current = _uiState.value.collections
        val mergeResult = mergeImportedCollections(current, imported)
        viewModelScope.launch {
            try {
                if (mergeResult.collections != current) {
                    collectionsDataStore.setCollections(mergeResult.collections)
                    try {
                        collectionSyncService.triggerPush()
                    } catch (_: Exception) {
                        // The local import is already committed; a sync failure must not roll it back.
                    }
                }
            } catch (ce: CancellationException) {
                throw ce
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoadingImport = false,
                        importError = context.getString(
                            R.string.collections_import_failed_save,
                            e.message ?: context.getString(R.string.error_unknown)
                        )
                    )
                }
                return@launch
            }
            _uiState.update {
                it.copy(
                    showImportDialog = false,
                    importText = "",
                    importError = null,
                    validationResult = null,
                    validatedJson = null,
                    importUrl = "",
                    importMode = ImportMode.FILE,
                    isLoadingImport = false,
                    importSummary = mergeResult.summary
                )
            }
        }
    }

    fun setImportMode(mode: ImportMode) {
        _uiState.update {
            it.copy(importMode = mode, importError = null, validationResult = null, validatedJson = null)
        }
    }

    fun updateImportUrl(url: String) {
        _uiState.update {
            it.copy(importUrl = url, importError = null, validationResult = null, validatedJson = null)
        }
    }

    fun validateJson(json: String) {
        val result = collectionsDataStore.validateCollectionsJson(json)
        _uiState.update {
            if (result.valid) {
                it.copy(validationResult = result, validatedJson = json, importError = null)
            } else {
                it.copy(validationResult = null, validatedJson = null, importError = result.error)
            }
        }
    }

    fun validateCurrentText() {
        validateJson(_uiState.value.importText.trim())
    }

    fun handleFileContent(content: String) {
        if (content.isBlank()) {
            _uiState.update {
                it.copy(importText = "", validationResult = null, validatedJson = null,
                    importError = context.getString(R.string.collections_import_file_empty))
            }
            return
        }
        if (content.toByteArray(Charsets.UTF_8).size > MAX_COLLECTION_IMPORT_BYTES) {
            handleFileReadError(tooLarge = true)
            return
        }
        _uiState.update { it.copy(importText = content) }
        validateJson(content)
    }

    fun handleFileReadError(tooLarge: Boolean = false) {
        _uiState.update {
            it.copy(
                importText = "",
                validationResult = null,
                validatedJson = null,
                importError = context.getString(
                    if (tooLarge) R.string.collections_import_file_too_large
                    else R.string.collections_import_file_read_failed
                )
            )
        }
    }

    fun fetchUrl() {
        val url = _uiState.value.importUrl.trim()
        if (url.isBlank()) {
            _uiState.update { it.copy(importError = context.getString(R.string.web_import_enter_url)) }
            return
        }
        _uiState.update { it.copy(isLoadingImport = true, importError = null) }
        viewModelScope.launch {
            try {
                val client = okhttp3.OkHttpClient.Builder()
                    .dns(com.nuvio.tv.core.network.IPv4FirstDns())
                    .socketFactory(com.nuvio.tv.core.network.NoDelaySocketFactory)
                    .build()
                val request = okhttp3.Request.Builder().url(url).build()
                // Read the body on IO too: execute() only returns the headers.
                val (code, body, tooLarge) = withContext(Dispatchers.IO) {
                    client.newCall(request).execute().use { response ->
                        val responseBody = response.body
                        val exceedsLimit = (responseBody?.contentLength() ?: -1L) > MAX_COLLECTION_IMPORT_BYTES
                        val content = if (response.isSuccessful && !exceedsLimit) {
                            responseBody?.byteStream()?.use { stream ->
                                val output = java.io.ByteArrayOutputStream()
                                val buffer = ByteArray(8 * 1024)
                                var total = 0
                                while (true) {
                                    val count = stream.read(buffer)
                                    if (count < 0) break
                                    total += count
                                    if (total > MAX_COLLECTION_IMPORT_BYTES) break
                                    output.write(buffer, 0, count)
                                }
                                if (total > MAX_COLLECTION_IMPORT_BYTES) null
                                else output.toString(Charsets.UTF_8.name())
                            }.orEmpty()
                        } else null
                        Triple(response.code, content, exceedsLimit)
                    }
                }
                if (tooLarge) {
                    _uiState.update {
                        it.copy(isLoadingImport = false, importError = context.getString(R.string.collections_import_file_too_large))
                    }
                    return@launch
                }
                if (body == null) {
                    _uiState.update {
                        it.copy(
                            isLoadingImport = false,
                            importError = context.getString(
                                R.string.collections_import_failed_fetch_http,
                                code
                            )
                        )
                    }
                    return@launch
                }
                _uiState.update { it.copy(importText = body, isLoadingImport = false) }
                validateJson(body)
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoadingImport = false,
                        importError = context.getString(
                            R.string.collections_import_failed_fetch_url,
                            e.message ?: context.getString(R.string.error_unknown)
                        )
                    )
                }
            }
        }
    }

    fun confirmImport() {
        val json = _uiState.value.validatedJson ?: _uiState.value.importText.trim()
        if (json.isBlank()) {
            _uiState.update { it.copy(importError = context.getString(R.string.collections_import_no_data)) }
            return
        }
        persistImportedCollections(json)
    }


}
