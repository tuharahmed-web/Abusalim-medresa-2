package com.example.ui

import android.net.Uri
import androidx.lifecycle.ViewModel
import com.example.data.CertificateData
import com.example.data.CertificateTemplate
import com.example.data.CoursePreset
import com.example.data.EthiopianCalendar
import com.example.data.ExportUiState
import com.example.data.GenderDua
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CertificateViewModel : ViewModel() {

    private val _certificate = MutableStateFlow(CertificateData())
    val certificate: StateFlow<CertificateData> = _certificate.asStateFlow()

    private val _exportState = MutableStateFlow<ExportUiState>(ExportUiState.Idle)
    val exportState: StateFlow<ExportUiState> = _exportState.asStateFlow()

    private val _selectedTab = MutableStateFlow(0)
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    private val _isFullPreviewOpen = MutableStateFlow(false)
    val isFullPreviewOpen: StateFlow<Boolean> = _isFullPreviewOpen.asStateFlow()

    fun selectTab(index: Int) {
        _selectedTab.value = index.coerceIn(0, 1)
    }

    fun openFullPreview() {
        _isFullPreviewOpen.value = true
    }

    fun closeFullPreview() {
        _isFullPreviewOpen.value = false
    }

    fun selectTemplate(template: CertificateTemplate) {
        _certificate.update { it.copy(template = template) }
    }

    fun updateStudentAm(value: String) {
        _certificate.update { it.copy(studentAm = value) }
    }

    fun updateStudentAr(value: String) {
        _certificate.update { it.copy(studentAr = value) }
    }

    fun updateStudentEn(value: String) {
        _certificate.update { it.copy(studentEn = value) }
    }

    fun updateCourseAm(value: String) {
        _certificate.update { it.copy(courseAm = value, selectedPreset = null) }
    }

    fun updateCourseAr(value: String) {
        _certificate.update { it.copy(courseAr = value, selectedPreset = null) }
    }

    fun updateCourseEn(value: String) {
        _certificate.update { it.copy(courseEn = value, selectedPreset = null) }
    }

    fun applyPreset(preset: CoursePreset) {
        val suffix = if (preset == CoursePreset.KITAB) " " else ""
        _certificate.update {
            it.copy(
                selectedPreset = preset,
                courseAm = preset.amharic + suffix,
                courseAr = preset.arabic + suffix,
                courseEn = preset.english + suffix,
            )
        }
    }

    fun updateDateEc(value: String) {
        _certificate.update { it.copy(dateEc = value) }
    }

    fun setTodayEthiopian() {
        _certificate.update { it.copy(dateEc = EthiopianCalendar.todayFormatted()) }
    }

    fun selectGender(gender: GenderDua) {
        _certificate.update { it.copy(gender = gender) }
    }

    fun updateCertNo(value: String) {
        _certificate.update { it.copy(certNo = value) }
    }

    fun setShowStamp(show: Boolean) {
        _certificate.update { it.copy(showStamp = show) }
    }

    fun setCustomLogo(uri: Uri?) {
        _certificate.update { it.copy(customLogoUri = uri) }
    }

    fun setCustomStamp(uri: Uri?) {
        _certificate.update { it.copy(customStampUri = uri) }
    }

    fun fillSample() {
        _certificate.update {
            it.copy(
                studentAm = "ጡሀር አሕመድ",
                studentAr = "طُهَار أَحْمَد",
                studentEn = "Tuhar Ahmed",
                selectedPreset = CoursePreset.QURAN,
                courseAm = CoursePreset.QURAN.amharic,
                courseAr = CoursePreset.QURAN.arabic,
                courseEn = CoursePreset.QURAN.english,
                certNo = "AOM-2019-014",
                gender = GenderDua.MALE,
                dateEc = EthiopianCalendar.todayFormatted(),
            )
        }
    }

    fun resetForm() {
        _certificate.update {
            it.copy(
                studentAm = "",
                studentAr = "",
                studentEn = "",
                selectedPreset = null,
                courseAm = "",
                courseAr = "",
                courseEn = "",
                certNo = "",
                gender = GenderDua.MALE,
                dateEc = EthiopianCalendar.todayFormatted(),
            )
        }
    }

    fun setExportWorking() {
        _exportState.value = ExportUiState.Working
    }

    fun setExportSuccess(message: String) {
        _exportState.value = ExportUiState.Success(message)
    }

    fun setExportError(message: String) {
        _exportState.value = ExportUiState.Error(message)
    }

    fun clearExportState() {
        _exportState.value = ExportUiState.Idle
    }
}
