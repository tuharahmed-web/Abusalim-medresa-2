package com.example.data

import android.net.Uri
import androidx.compose.runtime.Immutable

enum class CertificateTemplate(val id: String) {
    CLASSIC("classic"),
    ROYAL("royal"),
}

enum class GenderDua(
    val id: String,
    val arabicDua: String,
) {
    MALE(
        id = "male",
        arabicDua = "نسأل الله أن يزيده علماً نافعاً وعملاً صالحاً، وأن يوفقه في الدنيا والآخرة.",
    ),
    FEMALE(
        id = "female",
        arabicDua = "نسأل الله أن يزيدها علماً نافعاً وعملاً صالحاً، وأن يوفقها في الدنيا والآخرة.",
    ),
    PLURAL(
        id = "plural",
        arabicDua = "نسأل الله أن يزيدهم علماً نافعاً وعملاً صالحاً، وأن يوفقهم في الدنيا والآخرة.",
    ),
}

enum class CoursePreset(
    val id: String,
    val amharic: String,
    val arabic: String,
    val english: String,
) {
    QURAN(
        id = "quran",
        amharic = "ቁርኣን",
        arabic = "القرآن الكريم",
        english = "Quran",
    ),
    QAIDA(
        id = "qaida",
        amharic = "ቃዒዳ",
        arabic = "القاعدة النورانية",
        english = "Qaida Nooraniya",
    ),
    TAJWEED(
        id = "tajweed",
        amharic = "ተጅዊድ",
        arabic = "أحكام التجويد",
        english = "Tajweed",
    ),
    HIFZ(
        id = "hifz",
        amharic = "ሒፍዝ",
        arabic = "حفظ القرآن الكريم",
        english = "Quran Memorization (Hifz)",
    ),
    KITAB(
        id = "kitab",
        amharic = "ኪታብ",
        arabic = "كتاب",
        english = "Kitab",
    ),
}

@Immutable
data class CertificateData(
    val template: CertificateTemplate = CertificateTemplate.CLASSIC,
    val studentAm: String = "ጡሀር አሕመድ",
    val studentAr: String = "طُهَار أَحْمَد",
    val studentEn: String = "Tuhar Ahmed",
    val courseAm: String = CoursePreset.QURAN.amharic,
    val courseAr: String = CoursePreset.QURAN.arabic,
    val courseEn: String = CoursePreset.QURAN.english,
    val selectedPreset: CoursePreset? = CoursePreset.QURAN,
    val dateEc: String = EthiopianCalendar.todayFormatted(),
    val gender: GenderDua = GenderDua.MALE,
    val certNo: String = "AOM-2019-014",
    val showStamp: Boolean = true,
    val customLogoUri: Uri? = null,
    val customStampUri: Uri? = null,
) {
    val formattedDateEc: String
        get() = EthiopianCalendar.normalizeSuffix(dateEc)

    val displayCertNo: String
        get() = certNo.trim().let { if (it.isNotEmpty()) "No: $it" else "" }

    val fileBaseName: String
        get() {
            val raw = (studentEn.ifBlank { studentAm }).ifBlank { "certificate" }
            val sanitized = raw
                .trim()
                .replace(Regex("[^A-Za-z0-9_-]+"), "_")
                .trim('_')
            return "Abusalim_${sanitized.ifBlank { "Certificate" }}"
        }
}

sealed interface ExportUiState {
    data object Idle : ExportUiState
    data object Working : ExportUiState
    data class Success(val message: String) : ExportUiState
    data class Error(val message: String) : ExportUiState
}
