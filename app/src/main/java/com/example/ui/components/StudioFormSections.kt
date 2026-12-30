package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.CertificateData
import com.example.data.CertificateTemplate
import com.example.data.CoursePreset
import com.example.data.GenderDua
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.CreamCanvas
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldLight

@Composable
fun StudioHeroBanner(
    modifier: Modifier = Modifier,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_studio_banner_1798527544899)
    } else {
        null
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 7.2f)
            .clip(RoundedCornerShape(22.dp))
            .border(
                width = 1.5.dp,
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f),
                shape = RoundedCornerShape(22.dp),
            ),
    ) {
        AsyncImage(
            model = R.drawable.img_studio_banner_1798527544899,
            contentDescription = stringResource(R.string.cd_studio_banner),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            EmeraldDeep.copy(alpha = 0.25f),
                            EmeraldDeep.copy(alpha = 0.72f),
                        ),
                    ),
                ),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "مدرسة أبي سالم أونلاين",
                fontFamily = AmiriFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = GoldLight,
                maxLines = 1,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(R.string.studio_title_am),
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                maxLines = 1,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.studio_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = CreamCanvas.copy(alpha = 0.9f),
                textAlign = TextAlign.Center,
                maxLines = 1,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = EmeraldDeep.copy(alpha = 0.85f),
                border = BorderStroke(1.dp, GoldBright.copy(alpha = 0.8f)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = GoldBright,
                        modifier = Modifier.size(14.dp),
                    )
                    Text(
                        text = stringResource(R.string.studio_badge),
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldLight,
                    )
                }
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.secondary,
        fontWeight = FontWeight.Bold,
        modifier = modifier.padding(bottom = 8.dp),
    )
}

@Composable
fun StudioCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
fun TemplateSelectorSection(
    selected: CertificateTemplate,
    onSelect: (CertificateTemplate) -> Unit,
) {
    StudioCard {
        SectionHeader(title = stringResource(R.string.section_template))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            TemplateOptionCard(
                title = stringResource(R.string.tpl_classic_title),
                description = stringResource(R.string.tpl_classic_desc),
                isSelected = selected == CertificateTemplate.CLASSIC,
                isRoyal = false,
                onClick = { onSelect(CertificateTemplate.CLASSIC) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("template_classic_card"),
            )
            TemplateOptionCard(
                title = stringResource(R.string.tpl_royal_title),
                description = stringResource(R.string.tpl_royal_desc),
                isSelected = selected == CertificateTemplate.ROYAL,
                isRoyal = true,
                onClick = { onSelect(CertificateTemplate.ROYAL) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("template_royal_card"),
            )
        }
    }
}

@Composable
private fun TemplateOptionCard(
    title: String,
    description: String,
    isSelected: Boolean,
    isRoyal: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
    val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface

    Surface(
        shape = MaterialTheme.shapes.medium,
        color = bgColor,
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor),
        modifier = modifier
            .heightIn(min = 104.dp)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 48.dp, height = 34.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .border(1.5.dp, MaterialTheme.colorScheme.secondary, RoundedCornerShape(6.dp))
                        .background(
                            if (isRoyal) {
                                Brush.verticalGradient(
                                    0f to EmeraldDark,
                                    0.44f to EmeraldDark,
                                    0.44f to CreamCanvas,
                                    1f to CreamCanvas,
                                )
                            } else {
                                Brush.linearGradient(
                                    0f to EmeraldDark,
                                    0.22f to EmeraldDark,
                                    0.22f to CreamCanvas,
                                    0.78f to CreamCanvas,
                                    0.78f to EmeraldDark,
                                    1f to EmeraldDark,
                                )
                            },
                        ),
                )
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun StudentInfoSection(
    data: CertificateData,
    onStudentAmChange: (String) -> Unit,
    onStudentArChange: (String) -> Unit,
    onStudentEnChange: (String) -> Unit,
) {
    StudioCard {
        SectionHeader(title = stringResource(R.string.section_student))
        StudioTextField(
            value = data.studentAm,
            onValueChange = onStudentAmChange,
            label = stringResource(R.string.field_student_am),
            placeholder = stringResource(R.string.field_student_am_hint),
            modifier = Modifier.testTag("student_am_input"),
        )
        Spacer(modifier = Modifier.height(10.dp))
        StudioTextField(
            value = data.studentAr,
            onValueChange = onStudentArChange,
            label = stringResource(R.string.field_student_ar),
            placeholder = stringResource(R.string.field_student_ar_hint),
            isArabic = true,
            modifier = Modifier.testTag("student_ar_input"),
        )
        Spacer(modifier = Modifier.height(10.dp))
        StudioTextField(
            value = data.studentEn,
            onValueChange = onStudentEnChange,
            label = stringResource(R.string.field_student_en),
            placeholder = stringResource(R.string.field_student_en_hint),
            modifier = Modifier.testTag("student_en_input"),
        )
    }
}

@Composable
fun CourseAndMetaSection(
    data: CertificateData,
    onPresetSelected: (CoursePreset) -> Unit,
    onCourseAmChange: (String) -> Unit,
    onCourseArChange: (String) -> Unit,
    onCourseEnChange: (String) -> Unit,
    onDateChange: (String) -> Unit,
    onTodayClick: () -> Unit,
    onGenderSelect: (GenderDua) -> Unit,
    onCertNoChange: (String) -> Unit,
) {
    StudioCard {
        SectionHeader(title = stringResource(R.string.section_course))

        Text(
            text = stringResource(R.string.preset_label),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            CoursePreset.entries.forEach { preset ->
                val label = when (preset) {
                    CoursePreset.QURAN -> stringResource(R.string.preset_quran)
                    CoursePreset.QAIDA -> stringResource(R.string.preset_qaida)
                    CoursePreset.TAJWEED -> stringResource(R.string.preset_tajweed)
                    CoursePreset.HIFZ -> stringResource(R.string.preset_hifz)
                    CoursePreset.KITAB -> stringResource(R.string.preset_kitab)
                }
                FilterChip(
                    selected = data.selectedPreset == preset,
                    onClick = { onPresetSelected(preset) },
                    label = { Text(label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                    modifier = Modifier.testTag("preset_${preset.id}_chip"),
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        StudioTextField(
            value = data.courseAm,
            onValueChange = onCourseAmChange,
            label = stringResource(R.string.field_course_am),
            placeholder = stringResource(R.string.field_course_am_hint),
            modifier = Modifier.testTag("course_am_input"),
        )
        Spacer(modifier = Modifier.height(10.dp))
        StudioTextField(
            value = data.courseAr,
            onValueChange = onCourseArChange,
            label = stringResource(R.string.field_course_ar),
            placeholder = stringResource(R.string.field_course_ar_hint),
            isArabic = true,
            modifier = Modifier.testTag("course_ar_input"),
        )
        Spacer(modifier = Modifier.height(10.dp))
        StudioTextField(
            value = data.courseEn,
            onValueChange = onCourseEnChange,
            label = stringResource(R.string.field_course_en),
            placeholder = stringResource(R.string.field_course_en_hint),
            modifier = Modifier.testTag("course_en_input"),
        )

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            StudioTextField(
                value = data.dateEc,
                onValueChange = onDateChange,
                label = stringResource(R.string.field_date_ec),
                placeholder = stringResource(R.string.field_date_ec_hint),
                modifier = Modifier
                    .weight(1f)
                    .testTag("date_ec_input"),
            )
            OutlinedButton(
                onClick = onTodayClick,
                modifier = Modifier
                    .heightIn(min = 52.dp)
                    .padding(top = 6.dp)
                    .testTag("today_ec_button"),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary),
            ) {
                Icon(
                    imageVector = Icons.Rounded.CalendarMonth,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(stringResource(R.string.btn_today_ec), maxLines = 1)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.field_gender),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            GenderDua.entries.forEach { g ->
                val text = when (g) {
                    GenderDua.MALE -> stringResource(R.string.gender_male)
                    GenderDua.FEMALE -> stringResource(R.string.gender_female)
                    GenderDua.PLURAL -> stringResource(R.string.gender_plural)
                }
                FilterChip(
                    selected = data.gender == g,
                    onClick = { onGenderSelect(g) },
                    label = { Text(text, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("gender_${g.id}_chip"),
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        StudioTextField(
            value = data.certNo,
            onValueChange = onCertNoChange,
            label = stringResource(R.string.field_cert_no),
            placeholder = stringResource(R.string.field_cert_no_hint),
            modifier = Modifier.testTag("cert_no_input"),
        )
    }
}

@Composable
fun BrandingSection(
    data: CertificateData,
    onToggleStamp: (Boolean) -> Unit,
    onPickLogo: () -> Unit,
    onResetLogo: () -> Unit,
    onPickStamp: () -> Unit,
    onResetStamp: () -> Unit,
) {
    StudioCard {
        SectionHeader(title = stringResource(R.string.section_branding))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
                .clickable { onToggleStamp(!data.showStamp) }
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Verified,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = stringResource(R.string.toggle_stamp),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
            Switch(
                checked = data.showStamp,
                onCheckedChange = onToggleStamp,
                colors = SwitchDefaults.colors(checkedTrackColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier.testTag("toggle_stamp_switch"),
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            AssetPickerTile(
                label = stringResource(R.string.btn_pick_logo),
                hasCustom = data.customLogoUri != null,
                previewUri = data.customLogoUri,
                onPick = onPickLogo,
                onReset = onResetLogo,
                resetLabel = stringResource(R.string.btn_reset_logo),
                modifier = Modifier
                    .weight(1f)
                    .testTag("pick_logo_button"),
            )
            AssetPickerTile(
                label = stringResource(R.string.btn_pick_stamp),
                hasCustom = data.customStampUri != null,
                previewUri = data.customStampUri,
                onPick = onPickStamp,
                onReset = onResetStamp,
                resetLabel = stringResource(R.string.btn_reset_stamp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("pick_stamp_button"),
            )
        }
    }
}

@Composable
private fun AssetPickerTile(
    label: String,
    hasCustom: Boolean,
    previewUri: Any?,
    onPick: () -> Unit,
    onReset: () -> Unit,
    resetLabel: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onPick)
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .border(1.dp, MaterialTheme.colorScheme.secondary, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                if (previewUri != null) {
                    AsyncImage(
                        model = previewUri,
                        contentDescription = label,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    Icon(
                        imageVector = Icons.Rounded.Image,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(22.dp),
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = stringResource(if (hasCustom) R.string.custom_selected else R.string.default_emblem),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (hasCustom) {
                TextButton(
                    onClick = onReset,
                    modifier = Modifier.heightIn(min = 48.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(resetLabel, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

@Composable
private fun StudioTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    isArabic: Boolean = false,
) {
    val direction = if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            placeholder = { Text(placeholder) },
            singleLine = true,
            textStyle = if (isArabic) {
                TextStyle(
                    fontFamily = AmiriFontFamily,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Right,
                )
            } else {
                MaterialTheme.typography.bodyLarge
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            ),
            modifier = modifier.fillMaxWidth(),
        )
    }
}
