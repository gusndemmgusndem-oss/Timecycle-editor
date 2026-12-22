package com.example.ui

import android.app.Application
import android.net.Uri
import android.provider.OpenableColumns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.BatchOpType
import com.example.core.BatchTargetScope
import com.example.core.DiffEntry
import com.example.core.GtaTimeSlots
import com.example.core.ParameterCategory
import com.example.core.ParameterItem
import com.example.core.PreviewSceneState
import com.example.core.RgbColorGroup
import com.example.core.SessionStorage
import com.example.core.TimecycleTemplate
import com.example.core.TimecycleTemplates
import com.example.core.XmlTimecycleEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream

enum class StudioTab(val label: String) {
    STUDIO("Studio"),
    COLORS("Warna"),
    PARAMETERS("Parameter"),
    WORKSPACE("File & CI"),
}

data class TimecycleUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val statusMessage: String? = null,
    val filename: String = "template_extrasunny.xml",
    val isTemplate: Boolean = true,
    val activeTemplateId: String = TimecycleTemplates.defaultTemplate.id,
    val rootTagName: String = "timecycle_keyframe_data",
    val selectedTab: StudioTab = StudioTab.STUDIO,
    val previewHour: Float = 19.0f,
    val activeSlotIndex: Int = 8, // 19:00 Golden Hour default!
    val isPlayingCycle: Boolean = false,
    val compareOriginal: Boolean = false,
    val useByteRgbMode: Boolean = true, // true = 0..255, false = 0.00..1.00 / HDR
    val isPreviewExpanded: Boolean = false,
    val previewScene: PreviewSceneState? = null,
    val originalPreviewScene: PreviewSceneState? = null,
    val parameters: List<ParameterItem> = emptyList(),
    val colorGroups: List<RgbColorGroup> = emptyList(),
    val groupNames: List<String> = emptyList(),
    val selectedGroup: String = ALL_GROUPS,
    val selectedCategory: ParameterCategory = ParameterCategory.ALL,
    val searchQuery: String = "",
    val onlyModified: Boolean = false,
    val selectedParamIds: Set<String> = emptySet(),
    val editingColorGroup: RgbColorGroup? = null,
    val editingParameter: ParameterItem? = null,
    val isBatchSheetOpen: Boolean = false,
    val canUndo: Boolean = false,
    val canRedo: Boolean = false,
    val undoLabel: String? = null,
    val redoLabel: String? = null,
    val modifiedCount: Int = 0,
    val totalCount: Int = 0,
    val diffEntries: List<DiffEntry> = emptyList(),
    val pendingExportBytes: ByteArray? = null,
    val pendingExportFilename: String = "edited_timecycle.xml",
    val dataVersion: Int = 0,
) {
    val filteredParameters: List<ParameterItem>
        get() {
            val q = searchQuery.trim()
            return parameters.filter { p ->
                (selectedGroup == ALL_GROUPS || p.group == selectedGroup) &&
                    (selectedCategory == ParameterCategory.ALL || p.category == selectedCategory) &&
                    (!onlyModified || p.isModified) &&
                    (q.isEmpty() || p.tagName.contains(q, ignoreCase = true) || p.group.contains(q, ignoreCase = true))
            }
        }

    val filteredColorGroups: List<RgbColorGroup>
        get() {
            val q = searchQuery.trim()
            return colorGroups.filter { cg ->
                (selectedGroup == ALL_GROUPS || cg.group == selectedGroup) &&
                    (selectedCategory == ParameterCategory.ALL || cg.category == selectedCategory) &&
                    (!onlyModified || cg.isModified) &&
                    (q.isEmpty() || cg.displayLabel.contains(q, ignoreCase = true) ||
                        cg.baseName.contains(q, ignoreCase = true) ||
                        cg.group.contains(q, ignoreCase = true))
            }
        }

    companion object {
        const val ALL_GROUPS = "Semua Grup"
    }
}

class TimecycleViewModel(application: Application) : AndroidViewModel(application) {

    private val sessionStorage = SessionStorage(application)
    private var engine: XmlTimecycleEngine? = null
    private var cycleJob: Job? = null

    private val _uiState = MutableStateFlow(TimecycleUiState(isLoading = true))
    val uiState: StateFlow<TimecycleUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val restored = withContext(Dispatchers.IO) { sessionStorage.loadSession() }
            if (restored != null) {
                val success = loadBytesInternal(
                    bytes = restored.originalBytes,
                    filename = restored.filename,
                    isTemplate = restored.isTemplate,
                    templateId = if (restored.isTemplate) {
                        TimecycleTemplates.all.find { it.filename == restored.filename }?.id ?: ""
                    } else "",
                    initialSlot = restored.activeSlot,
                )
                if (success) {
                    applySessionOverridesIfChanged(restored.currentBytes)
                    return@launch
                }
            }
            loadTemplate(TimecycleTemplates.defaultTemplate)
        }
    }

    private suspend fun applySessionOverridesIfChanged(savedCurrentBytes: ByteArray) {
        val currentEngine = engine ?: return
        val restoredDiff = withContext(Dispatchers.Default) {
            runCatching {
                val savedEngine = XmlTimecycleEngine(savedCurrentBytes)
                val savedMap = savedEngine.snapshotParameters().associateBy { it.id }
                currentEngine.snapshotParameters().mapNotNull { orig ->
                    val saved = savedMap[orig.id]
                    if (saved != null && saved.currentRaw != orig.currentRaw &&
                        saved.tokens.size == orig.tokens.size
                    ) {
                        com.example.core.ParamEdit(orig.id, orig.currentRaw, saved.currentRaw)
                    } else null
                }
            }.getOrNull().orEmpty()
        }
        if (restoredDiff.isNotEmpty()) {
            currentEngine.applyEditsAtomic("Pulihkan Sesi", restoredDiff)
            syncStateFromEngine(status = "Sesi sebelumnya dipulihkan (${restoredDiff.size} perubahan)")
        }
    }

    fun selectTab(tab: StudioTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun togglePreviewExpanded() {
        _uiState.update { it.copy(isPreviewExpanded = !it.isPreviewExpanded) }
    }

    fun toggleCompareOriginal() {
        _uiState.update { it.copy(compareOriginal = !it.compareOriginal) }
    }

    fun toggleColorUnitMode() {
        _uiState.update { it.copy(useByteRgbMode = !it.useByteRgbMode) }
    }

    fun setOnlyModified(enabled: Boolean) {
        _uiState.update { it.copy(onlyModified = enabled) }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectGroup(group: String) {
        _uiState.update { it.copy(selectedGroup = group) }
    }

    fun selectCategory(category: ParameterCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun clearStatus() {
        _uiState.update { it.copy(statusMessage = null) }
    }

    fun setPreviewHour(hour: Float) {
        val h = ((hour % 24f) + 24f) % 24f
        val slot = GtaTimeSlots.nearestSlotIndex(h)
        val e = engine
        val live = e?.samplePreviewScene(h, useOriginal = false)
        val orig = e?.samplePreviewScene(h, useOriginal = true)
        _uiState.update {
            it.copy(
                previewHour = h,
                activeSlotIndex = slot,
                previewScene = live,
                originalPreviewScene = orig,
            )
        }
    }

    fun selectSlot(slotIndex: Int) {
        val clamped = slotIndex.coerceIn(0, GtaTimeSlots.HOURS.lastIndex)
        val hour = GtaTimeSlots.HOURS[clamped].toFloat()
        val e = engine
        _uiState.update {
            it.copy(
                activeSlotIndex = clamped,
                previewHour = hour,
                previewScene = e?.samplePreviewScene(hour, useOriginal = false),
                originalPreviewScene = e?.samplePreviewScene(hour, useOriginal = true),
            )
        }
    }

    fun togglePlayCycle() {
        val currentlyPlaying = _uiState.value.isPlayingCycle
        if (currentlyPlaying) {
            cycleJob?.cancel()
            cycleJob = null
            _uiState.update { it.copy(isPlayingCycle = false) }
        } else {
            _uiState.update { it.copy(isPlayingCycle = true) }
            cycleJob = viewModelScope.launch {
                while (isActive) {
                    val nextHour = (_uiState.value.previewHour + 0.08f) % 24f
                    setPreviewHour(nextHour)
                    delay(32L)
                }
            }
        }
    }

    fun loadTemplate(template: TimecycleTemplate) {
        viewModelScope.launch {
            loadBytesInternal(
                bytes = template.xmlContent.toByteArray(Charsets.UTF_8),
                filename = template.filename,
                isTemplate = true,
                templateId = template.id,
                initialSlot = _uiState.value.activeSlotIndex,
            )
            persistSession()
        }
    }

    fun openXmlFromUri(uri: Uri) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val cr = getApplication<Application>().contentResolver
                    val name = cr.query(uri, null, null, null, null)?.use { c ->
                        if (c.moveToFirst()) {
                            val idx = c.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                            if (idx >= 0) c.getString(idx) else null
                        } else null
                    } ?: "timecycle.xml"
                    val bytes = cr.openInputStream(uri)?.use { input ->
                        val out = ByteArrayOutputStream()
                        val buf = ByteArray(8192)
                        while (true) {
                            val n = input.read(buf)
                            if (n < 0) break
                            require(out.size() + n <= MAX_FILE_BYTES) {
                                "Ukuran file melebihi batas 32 MB."
                            }
                            out.write(buf, 0, n)
                        }
                        out.toByteArray()
                    } ?: error("Tidak dapat membaca file dari URI.")
                    name to bytes
                }
            }
            result.onSuccess { (name, bytes) ->
                val ok = loadBytesInternal(
                    bytes = bytes,
                    filename = name,
                    isTemplate = false,
                    templateId = "",
                    initialSlot = 8,
                )
                if (ok) {
                    persistSession()
                }
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = err.message ?: "Gagal membuka file XML.",
                    )
                }
            }
        }
    }

    private suspend fun loadBytesInternal(
        bytes: ByteArray,
        filename: String,
        isTemplate: Boolean,
        templateId: String,
        initialSlot: Int,
    ): Boolean {
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        val result = withContext(Dispatchers.Default) {
            runCatching { XmlTimecycleEngine(bytes) }
        }
        return result.fold(
            onSuccess = { loaded ->
                engine = loaded
                val slot = initialSlot.coerceIn(0, GtaTimeSlots.HOURS.lastIndex)
                val hour = GtaTimeSlots.HOURS[slot].toFloat()
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        filename = filename,
                        isTemplate = isTemplate,
                        activeTemplateId = templateId,
                        rootTagName = loaded.rootTagName,
                        groupNames = listOf(TimecycleUiState.ALL_GROUPS) + loaded.groupNames,
                        selectedGroup = TimecycleUiState.ALL_GROUPS,
                        selectedCategory = ParameterCategory.ALL,
                        selectedParamIds = emptySet(),
                        searchQuery = "",
                        onlyModified = false,
                        compareOriginal = false,
                        activeSlotIndex = slot,
                        previewHour = hour,
                        statusMessage = if (isTemplate) "Template dimuat: $filename" else "File dimuat: $filename (${loaded.totalParameterCount()} param)",
                    )
                }
                syncStateFromEngine()
                true
            },
            onFailure = { err ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = err.message ?: "XML tidak valid.",
                    )
                }
                false
            },
        )
    }

    fun restoreOriginal() {
        val e = engine ?: return
        viewModelScope.launch {
            val bytes = e.originalBytes
            val current = _uiState.value
            loadBytesInternal(
                bytes = bytes,
                filename = current.filename,
                isTemplate = current.isTemplate,
                templateId = current.activeTemplateId,
                initialSlot = current.activeSlotIndex,
            )
            persistSession()
            _uiState.update { it.copy(statusMessage = "Semua nilai dikembalikan ke file asli.") }
        }
    }

    fun undo() {
        val cmd = engine?.undo() ?: return
        syncStateFromEngine(status = "Undo: ${cmd.label}")
        persistSessionAsync()
    }

    fun redo() {
        val cmd = engine?.redo() ?: return
        syncStateFromEngine(status = "Redo: ${cmd.label}")
        persistSessionAsync()
    }

    fun openColorPicker(group: RgbColorGroup) {
        _uiState.update { it.copy(editingColorGroup = group) }
    }

    fun openColorPickerByKeyword(keyword: String) {
        val cg = _uiState.value.colorGroups.firstOrNull {
            it.baseName.equals(keyword, ignoreCase = true)
        } ?: _uiState.value.colorGroups.firstOrNull {
            it.baseName.contains(keyword, ignoreCase = true)
        }
        if (cg != null) {
            _uiState.update { it.copy(editingColorGroup = cg) }
        }
    }

    fun closeColorPicker() {
        _uiState.update { it.copy(editingColorGroup = null) }
    }

    fun applyColorPick(
        colorGroup: RgbColorGroup,
        r: Float,
        g: Float,
        b: Float,
        slotIndices: Set<Int>,
        closeAfter: Boolean = true,
    ) {
        val e = engine ?: return
        val changed = e.editColorGroup(colorGroup, r, g, b, slotIndices)
        if (changed) {
            syncStateFromEngine(
                status = "Warna ${colorGroup.displayLabel} diperbarui (${slotIndices.size} slot)",
            )
            persistSessionAsync()
        }
        if (closeAfter) {
            _uiState.update { it.copy(editingColorGroup = null) }
        } else {
            val refreshed = e.snapshotColorGroups().find { it.id == colorGroup.id }
            _uiState.update { it.copy(editingColorGroup = refreshed) }
        }
    }

    fun openParameterEditor(param: ParameterItem) {
        _uiState.update { it.copy(editingParameter = param) }
    }

    fun closeParameterEditor() {
        _uiState.update { it.copy(editingParameter = null) }
    }

    fun applyParameterRaw(paramId: String, newRaw: String): String? {
        val e = engine ?: return "Editor belum siap."
        return try {
            val changed = e.editParameterRaw(paramId, newRaw, "Edit ${e.parameterById(paramId)?.tagName ?: "Param"}")
            if (changed) {
                syncStateFromEngine(status = "Parameter diperbarui")
                persistSessionAsync()
            }
            _uiState.update { it.copy(editingParameter = null) }
            null
        } catch (t: Throwable) {
            t.message ?: "Nilai tidak valid."
        }
    }

    /**
     * Quick real-time scalar adjustment from the Studio tab (e.g. exposure, bloom, fog, saturation).
     */
    fun updateScalarByKeyword(keyword: String, newValue: Float) {
        val e = engine ?: return
        val state = _uiState.value
        val param = state.parameters.firstOrNull {
            it.tagName.equals(keyword, ignoreCase = true)
        } ?: state.parameters.firstOrNull {
            it.tagName.contains(keyword, ignoreCase = true)
        } ?: return

        val slot = state.activeSlotIndex.coerceIn(0, (param.slotCount - 1).coerceAtLeast(0))
        val tokens = param.tokens.toMutableList()
        if (tokens[slot] == ParameterItem.PLACEHOLDER) return
        tokens[slot] = com.example.core.ColorMath.formatLikeToken(newValue.toDouble(), param.initialTokens[slot])
        runCatching {
            val changed = e.editParameterRaw(param.id, tokens.joinToString(" "), "Sesuaikan ${param.tagName}")
            if (changed) {
                syncStateFromEngine()
                persistSessionAsync()
            }
        }
    }

    fun toggleParamSelection(paramId: String) {
        _uiState.update { state ->
            val next = if (paramId in state.selectedParamIds) {
                state.selectedParamIds - paramId
            } else {
                state.selectedParamIds + paramId
            }
            state.copy(selectedParamIds = next)
        }
    }

    fun selectAllFiltered() {
        val ids = _uiState.value.filteredParameters.map { it.id }.toSet()
        _uiState.update { it.copy(selectedParamIds = ids) }
    }

    fun clearSelection() {
        _uiState.update { it.copy(selectedParamIds = emptySet()) }
    }

    fun selectColorGroupParams(colorGroup: RgbColorGroup) {
        val ids = setOf(colorGroup.rParamId, colorGroup.gParamId, colorGroup.bParamId)
        _uiState.update { state ->
            val allSelected = ids.all { it in state.selectedParamIds }
            val next = if (allSelected) state.selectedParamIds - ids else state.selectedParamIds + ids
            state.copy(selectedParamIds = next)
        }
    }

    fun openBatchSheet() {
        _uiState.update { it.copy(isBatchSheetOpen = true) }
    }

    fun closeBatchSheet() {
        _uiState.update { it.copy(isBatchSheetOpen = false) }
    }

    fun executeBatchEdit(
        scope: BatchTargetScope,
        slotIndices: Set<Int>,
        opType: BatchOpType,
        numericArg: Double,
        tintRgb: Triple<Float, Float, Float>,
    ) {
        val e = engine ?: return
        val state = _uiState.value
        val targets = when (scope) {
            BatchTargetScope.SELECTED -> state.selectedParamIds
            BatchTargetScope.FILTERED -> state.filteredParameters.map { it.id }.toSet()
            BatchTargetScope.ACTIVE_GROUP -> {
                if (state.selectedGroup == TimecycleUiState.ALL_GROUPS) {
                    state.parameters.map { it.id }.toSet()
                } else {
                    state.parameters.filter { it.group == state.selectedGroup }.map { it.id }.toSet()
                }
            }
        }
        if (targets.isEmpty() || slotIndices.isEmpty()) {
            _uiState.update { it.copy(errorMessage = "Pilih minimal 1 parameter dan 1 slot waktu.") }
            return
        }
        viewModelScope.launch {
            val count = withContext(Dispatchers.Default) {
                e.applyBatchOperation(
                    targetIds = targets,
                    slotIndices = slotIndices,
                    opType = opType,
                    numericArg = numericArg,
                    activeSlotIndex = state.activeSlotIndex,
                    tintRgb = tintRgb,
                )
            }
            _uiState.update { it.copy(isBatchSheetOpen = false) }
            syncStateFromEngine(
                status = if (count > 0) "Batch selesai: $count parameter diubah (${slotIndices.size} slot)"
                else "Tidak ada nilai yang berubah.",
            )
            persistSessionAsync()
        }
    }

    fun prepareExport(backupOriginal: Boolean) {
        val e = engine ?: return
        viewModelScope.launch {
            val bytes = withContext(Dispatchers.Default) {
                if (backupOriginal) e.originalBytes else e.exportBytes()
            }
            val base = _uiState.value.filename
            val suggested = if (backupOriginal) "original_$base" else "edited_$base"
            _uiState.update {
                it.copy(
                    pendingExportBytes = bytes,
                    pendingExportFilename = suggested,
                )
            }
        }
    }

    fun writePendingExport(uri: Uri) {
        val bytes = _uiState.value.pendingExportBytes ?: return
        viewModelScope.launch {
            val res = withContext(Dispatchers.IO) {
                runCatching {
                    getApplication<Application>().contentResolver
                        .openOutputStream(uri, "wt")?.use { out ->
                            out.write(bytes)
                        } ?: error("Tidak dapat membuka file output.")
                }
            }
            res.onSuccess {
                _uiState.update {
                    it.copy(
                        pendingExportBytes = null,
                        statusMessage = "XML berhasil disimpan (${bytes.size / 1024} KB)",
                    )
                }
            }.onFailure { err ->
                _uiState.update {
                    it.copy(
                        pendingExportBytes = null,
                        errorMessage = err.message ?: "Gagal menyimpan file XML.",
                    )
                }
            }
        }
    }

    fun clearPendingExport() {
        _uiState.update { it.copy(pendingExportBytes = null) }
    }

    private fun syncStateFromEngine(status: String? = null) {
        val e = engine ?: return
        val hour = _uiState.value.previewHour
        val params = e.snapshotParameters()
        val colors = e.snapshotColorGroups()
        val diffs = e.diffEntries()
        val live = e.samplePreviewScene(hour, useOriginal = false)
        val orig = e.samplePreviewScene(hour, useOriginal = true)
        _uiState.update { state ->
            state.copy(
                parameters = params,
                colorGroups = colors,
                previewScene = live,
                originalPreviewScene = orig,
                canUndo = e.canUndo(),
                canRedo = e.canRedo(),
                undoLabel = e.undoLabel(),
                redoLabel = e.redoLabel(),
                modifiedCount = e.modifiedCount(),
                totalCount = e.totalParameterCount(),
                diffEntries = diffs,
                dataVersion = state.dataVersion + 1,
                statusMessage = status ?: state.statusMessage,
            )
        }
    }

    private fun persistSessionAsync() {
        viewModelScope.launch(Dispatchers.IO) { persistSession() }
    }

    private fun persistSession() {
        val e = engine ?: return
        val state = _uiState.value
        runCatching {
            sessionStorage.saveSession(
                filename = state.filename,
                isTemplate = state.isTemplate,
                activeSlot = state.activeSlotIndex,
                originalBytes = e.originalBytes,
                currentBytes = e.exportBytes(),
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        cycleJob?.cancel()
    }

    companion object {
        private const val MAX_FILE_BYTES = 32 * 1024 * 1024
    }
}
