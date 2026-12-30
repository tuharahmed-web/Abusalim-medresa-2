package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.certificate.CertificateExporter
import com.example.certificate.CertificateTypefaces
import com.example.data.CertificateData
import com.example.data.CertificateTemplate
import com.example.data.CoursePreset
import com.example.data.ExportUiState
import com.example.data.GenderDua
import com.example.ui.components.BrandingSection
import com.example.ui.components.CertificatePreviewCanvas
import com.example.ui.components.CourseAndMetaSection
import com.example.ui.components.ExportActionCard
import com.example.ui.components.StudentInfoSection
import com.example.ui.components.StudioHeroBanner
import com.example.ui.components.TemplateSelectorSection
import com.example.ui.theme.EmeraldDeep
import com.example.ui.theme.EmeraldNight
import com.example.ui.theme.GoldLight
import kotlinx.coroutines.launch

@Composable
fun StudioScreen(
    viewModel: CertificateViewModel = viewModel(),
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val data by viewModel.certificate.collectAsStateWithLifecycle()
    val exportState by viewModel.exportState.collectAsStateWithLifecycle()
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val isFullPreviewOpen by viewModel.isFullPreviewOpen.collectAsStateWithLifecycle()

    val fonts = remember(context) { CertificateTypefaces.load(context) }

    val logoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) viewModel.setCustomLogo(uri)
    }

    val stampPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        if (uri != null) viewModel.setCustomStamp(uri)
    }

    val msgSavedPdf = stringResource(R.string.export_saved_pdf)
    val msgSavedPng = stringResource(R.string.export_saved_png)
    val msgSample = stringResource(R.string.sample_filled_msg)
    val msgReset = stringResource(R.string.form_reset_msg)
    val msgDateUpdated = stringResource(R.string.date_updated_msg)

    LaunchedEffect(exportState) {
        when (val state = exportState) {
            is ExportUiState.Success -> {
                snackbarHostState.showSnackbar(state.message)
                viewModel.clearExportState()
            }
            is ExportUiState.Error -> {
                snackbarHostState.showSnackbar(state.message)
                viewModel.clearExportState()
            }
            else -> Unit
        }
    }

    val onExportPdf: () -> Unit = {
        scope.launch {
            viewModel.setExportWorking()
            CertificateExporter.exportPdfAndShare(context, data, fonts)
                .onSuccess { viewModel.setExportSuccess(msgSavedPdf) }
                .onFailure { err ->
                    viewModel.setExportError(
                        context.getString(R.string.export_failed, err.localizedMessage ?: "error"),
                    )
                }
        }
    }

    val onExportPng: () -> Unit = {
        scope.launch {
            viewModel.setExportWorking()
            CertificateExporter.exportPngToGallery(context, data, fonts)
                .onSuccess { viewModel.setExportSuccess(msgSavedPng) }
                .onFailure { err ->
                    viewModel.setExportError(
                        context.getString(R.string.export_failed, err.localizedMessage ?: "error"),
                    )
                }
        }
    }

    val onPrint: () -> Unit = {
        CertificateExporter.printCertificate(context, data, fonts)
    }

    val onPickLogo: () -> Unit = {
        logoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
    }

    val onPickStamp: () -> Unit = {
        stampPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
    }

    val onFillSample: () -> Unit = {
        viewModel.fillSample()
        scope.launch { snackbarHostState.showSnackbar(msgSample) }
    }

    val onResetForm: () -> Unit = {
        viewModel.resetForm()
        scope.launch { snackbarHostState.showSnackbar(msgReset) }
    }

    val onTodayClick: () -> Unit = {
        viewModel.setTodayEthiopian()
        scope.launch { snackbarHostState.showSnackbar(msgDateUpdated) }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        val isWideScreen = maxWidth >= 840.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!isWideScreen) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp,
                    ) {
                        NavigationBarItem(
                            selected = selectedTab == 0,
                            onClick = { viewModel.selectTab(0) },
                            icon = {
                                Icon(
                                    imageVector = if (selectedTab == 0) Icons.Rounded.EditNote else Icons.Outlined.EditNote,
                                    contentDescription = stringResource(R.string.tab_design),
                                )
                            },
                            label = { Text(stringResource(R.string.tab_design)) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            ),
                            modifier = Modifier.testTag("tab_design_button"),
                        )
                        NavigationBarItem(
                            selected = selectedTab == 1,
                            onClick = { viewModel.selectTab(1) },
                            icon = {
                                Icon(
                                    imageVector = if (selectedTab == 1) Icons.Rounded.WorkspacePremium else Icons.Outlined.WorkspacePremium,
                                    contentDescription = stringResource(R.string.tab_preview),
                                )
                            },
                            label = { Text(stringResource(R.string.tab_preview)) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            ),
                            modifier = Modifier.testTag("tab_preview_button"),
                        )
                    }
                }
            },
        ) { innerPadding ->
            if (isWideScreen) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .imePadding(),
                ) {
                    EditorPane(
                        data = data,
                        isWorking = exportState is ExportUiState.Working,
                        showMiniPreview = false,
                        fonts = fonts,
                        onSelectTemplate = viewModel::selectTemplate,
                        onStudentAmChange = viewModel::updateStudentAm,
                        onStudentArChange = viewModel::updateStudentAr,
                        onStudentEnChange = viewModel::updateStudentEn,
                        onPresetSelected = viewModel::applyPreset,
                        onCourseAmChange = viewModel::updateCourseAm,
                        onCourseArChange = viewModel::updateCourseAr,
                        onCourseEnChange = viewModel::updateCourseEn,
                        onDateChange = viewModel::updateDateEc,
                        onTodayClick = onTodayClick,
                        onGenderSelect = viewModel::selectGender,
                        onCertNoChange = viewModel::updateCertNo,
                        onToggleStamp = viewModel::setShowStamp,
                        onPickLogo = onPickLogo,
                        onResetLogo = { viewModel.setCustomLogo(null) },
                        onPickStamp = onPickStamp,
                        onResetStamp = { viewModel.setCustomStamp(null) },
                        onExportPdf = onExportPdf,
                        onExportPng = onExportPng,
                        onPrint = onPrint,
                        onFillSample = onFillSample,
                        onResetForm = onResetForm,
                        onOpenFullPreview = viewModel::openFullPreview,
                        modifier = Modifier
                            .width(420.dp)
                            .fillMaxHeight(),
                    )
                    LivePreviewStage(
                        data = data,
                        fonts = fonts,
                        isWorking = exportState is ExportUiState.Working,
                        onExportPdf = onExportPdf,
                        onExportPng = onExportPng,
                        onPrint = onPrint,
                        onOpenFullPreview = viewModel::openFullPreview,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                    )
                }
            } else {
                if (selectedTab == 0) {
                    EditorPane(
                        data = data,
                        isWorking = exportState is ExportUiState.Working,
                        showMiniPreview = true,
                        fonts = fonts,
                        onSelectTemplate = viewModel::selectTemplate,
                        onStudentAmChange = viewModel::updateStudentAm,
                        onStudentArChange = viewModel::updateStudentAr,
                        onStudentEnChange = viewModel::updateStudentEn,
                        onPresetSelected = viewModel::applyPreset,
                        onCourseAmChange = viewModel::updateCourseAm,
                        onCourseArChange = viewModel::updateCourseAr,
                        onCourseEnChange = viewModel::updateCourseEn,
                        onDateChange = viewModel::updateDateEc,
                        onTodayClick = onTodayClick,
                        onGenderSelect = viewModel::selectGender,
                        onCertNoChange = viewModel::updateCertNo,
                        onToggleStamp = viewModel::setShowStamp,
                        onPickLogo = onPickLogo,
                        onResetLogo = { viewModel.setCustomLogo(null) },
                        onPickStamp = onPickStamp,
                        onResetStamp = { viewModel.setCustomStamp(null) },
                        onExportPdf = onExportPdf,
                        onExportPng = onExportPng,
                        onPrint = onPrint,
                        onFillSample = onFillSample,
                        onResetForm = onResetForm,
                        onOpenFullPreview = viewModel::openFullPreview,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .imePadding(),
                    )
                } else {
                    BackHandler {
                        viewModel.selectTab(0)
                    }
                    LivePreviewStage(
                        data = data,
                        fonts = fonts,
                        isWorking = exportState is ExportUiState.Working,
                        onExportPdf = onExportPdf,
                        onExportPng = onExportPng,
                        onPrint = onPrint,
                        onOpenFullPreview = viewModel::openFullPreview,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                    )
                }
            }
        }
    }

    AnimatedVisibility(
        visible = isFullPreviewOpen,
        enter = fadeIn() + scaleIn(initialScale = 0.96f),
        exit = fadeOut() + scaleOut(targetScale = 0.96f),
    ) {
        FullscreenPreviewDialog(
            data = data,
            fonts = fonts,
            onDismiss = viewModel::closeFullPreview,
        )
    }
}

@Composable
private fun EditorPane(
    data: CertificateData,
    isWorking: Boolean,
    showMiniPreview: Boolean,
    fonts: CertificateTypefaces,
    onSelectTemplate: (CertificateTemplate) -> Unit,
    onStudentAmChange: (String) -> Unit,
    onStudentArChange: (String) -> Unit,
    onStudentEnChange: (String) -> Unit,
    onPresetSelected: (CoursePreset) -> Unit,
    onCourseAmChange: (String) -> Unit,
    onCourseArChange: (String) -> Unit,
    onCourseEnChange: (String) -> Unit,
    onDateChange: (String) -> Unit,
    onTodayClick: () -> Unit,
    onGenderSelect: (GenderDua) -> Unit,
    onCertNoChange: (String) -> Unit,
    onToggleStamp: (Boolean) -> Unit,
    onPickLogo: () -> Unit,
    onResetLogo: () -> Unit,
    onPickStamp: () -> Unit,
    onResetStamp: () -> Unit,
    onExportPdf: () -> Unit,
    onExportPng: () -> Unit,
    onPrint: () -> Unit,
    onFillSample: () -> Unit,
    onResetForm: () -> Unit,
    onOpenFullPreview: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item(key = "banner") {
            Box(modifier = Modifier.widthIn(max = 600.dp)) {
                StudioHeroBanner()
            }
        }

        if (showMiniPreview) {
            item(key = "mini_preview") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onOpenFullPreview),
                    ) {
                        CertificatePreviewCanvas(
                            data = data,
                            fonts = fonts,
                            enableZoom = false,
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                    ) {
                        TextButton(
                            onClick = onOpenFullPreview,
                            modifier = Modifier.testTag("open_full_preview_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Fullscreen,
                                contentDescription = stringResource(R.string.cd_fullscreen),
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(stringResource(R.string.btn_preview_full))
                        }
                    }
                }
            }
        }

        item(key = "template") {
            Box(modifier = Modifier.widthIn(max = 600.dp)) {
                TemplateSelectorSection(
                    selected = data.template,
                    onSelect = onSelectTemplate,
                )
            }
        }

        item(key = "student") {
            Box(modifier = Modifier.widthIn(max = 600.dp)) {
                StudentInfoSection(
                    data = data,
                    onStudentAmChange = onStudentAmChange,
                    onStudentArChange = onStudentArChange,
                    onStudentEnChange = onStudentEnChange,
                )
            }
        }

        item(key = "course") {
            Box(modifier = Modifier.widthIn(max = 600.dp)) {
                CourseAndMetaSection(
                    data = data,
                    onPresetSelected = onPresetSelected,
                    onCourseAmChange = onCourseAmChange,
                    onCourseArChange = onCourseArChange,
                    onCourseEnChange = onCourseEnChange,
                    onDateChange = onDateChange,
                    onTodayClick = onTodayClick,
                    onGenderSelect = onGenderSelect,
                    onCertNoChange = onCertNoChange,
                )
            }
        }

        item(key = "branding") {
            Box(modifier = Modifier.widthIn(max = 600.dp)) {
                BrandingSection(
                    data = data,
                    onToggleStamp = onToggleStamp,
                    onPickLogo = onPickLogo,
                    onResetLogo = onResetLogo,
                    onPickStamp = onPickStamp,
                    onResetStamp = onResetStamp,
                )
            }
        }

        item(key = "export") {
            Box(modifier = Modifier.widthIn(max = 600.dp)) {
                ExportActionCard(
                    isWorking = isWorking,
                    onExportPdf = onExportPdf,
                    onExportPng = onExportPng,
                    onPrint = onPrint,
                    onFillSample = onFillSample,
                    onReset = onResetForm,
                )
            }
        }

        item(key = "bottom_spacer") {
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun LivePreviewStage(
    data: CertificateData,
    fonts: CertificateTypefaces,
    isWorking: Boolean,
    onExportPdf: () -> Unit,
    onExportPng: () -> Unit,
    onPrint: () -> Unit,
    onOpenFullPreview: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(
                Brush.verticalGradient(
                    colors = listOf(EmeraldDeep, EmeraldNight),
                ),
            )
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 920.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.studio_title_am),
                    style = MaterialTheme.typography.titleMedium,
                    color = GoldLight,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = stringResource(R.string.preview_tip),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.78f),
                )
            }
            IconButton(
                onClick = onOpenFullPreview,
                modifier = Modifier.testTag("stage_fullscreen_button"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Fullscreen,
                    contentDescription = stringResource(R.string.cd_fullscreen),
                    tint = GoldLight,
                )
            }
        }

        CertificatePreviewCanvas(
            data = data,
            fonts = fonts,
            enableZoom = true,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 960.dp),
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
        ) {
            ExportActionCard(
                isWorking = isWorking,
                onExportPdf = onExportPdf,
                onExportPng = onExportPng,
                onPrint = onPrint,
                onFillSample = {},
                onReset = {},
                showFormUtilities = false,
            )
        }
    }
}

@Composable
private fun FullscreenPreviewDialog(
    data: CertificateData,
    fonts: CertificateTypefaces,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        BackHandler(onBack = onDismiss)
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = EmeraldNight,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.preview_tip),
                        style = MaterialTheme.typography.bodySmall,
                        color = GoldLight.copy(alpha = 0.9f),
                        textAlign = TextAlign.Start,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 8.dp),
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("close_fullscreen_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.cd_close),
                            tint = Color.White,
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center,
                ) {
                    CertificatePreviewCanvas(
                        data = data,
                        fonts = fonts,
                        enableZoom = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
