package pl.tronshark.airmouse.screen.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.TopAppBarDefaults.TopAppBarExpandedHeight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.LocalContentColor
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import pl.tronshark.airmouse.core.ui.theme.AirMouseDevicePreview
import pl.tronshark.airmouse.screen.settings.components.ResetSettingsDialog
import pl.tronshark.airmouse.screen.settings.components.SettingsTopAppBar
import pl.tronshark.airmouse.screen.settings.tab.mouse.SettingsMouseTab
import pl.tronshark.airmouse.screen.settings.tab.scroll.SettingsScrollTab

@Composable
fun SettingsScreen(
    paddingValues: PaddingValues = PaddingValues(),
    navigationHazeState: HazeState,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    // @formatter:off
    SettingsScreenContent(
        state = state,
        navigationHazeState = navigationHazeState,
        paddingValues = paddingValues,
        resetSettingsDialogClicked = { viewModel.onViewAction(SettingsViewAction.ToggleResetDialog(it)) },
        resetSettings = { viewModel.onViewAction(SettingsViewAction.ResetSettings) }
    )
    // @formatter:on
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsScreenContent(
    state: SettingsScreenState,
    navigationHazeState: HazeState,
    paddingValues: PaddingValues,
    resetSettingsDialogClicked: (Boolean) -> Unit = {},
    resetSettings: () -> Unit = {}
) {
    val localDensity = LocalDensity.current
    val localHazeState = rememberHazeState()
    val pagerState = rememberPagerState { SettingTabs.entries.size }
    var topAppBarHeight by remember { mutableStateOf(TopAppBarExpandedHeight) }
    val contentPadding = rememberPagerContentPadding(paddingValues, topAppBarHeight)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF17112A), Color(0xFF0A0914), Color(0xFF120D1F))
                )
            )
    ) {
        MaterialTheme(
            colorScheme = darkColorScheme(
                primary = Color(0xFFFF7AE2),
                onPrimary = Color.White,
                secondary = Color(0xFFB9A7FF),
                onSecondary = Color.White,
                background = Color(0xFF0A0914),
                onBackground = Color(0xFFF7F1FF),
                surface = Color(0xFF1A132B),
                onSurface = Color(0xFFF7F1FF),
                surfaceVariant = Color(0xFF2A203D),
                onSurfaceVariant = Color(0xFFDCCFEE),
                outline = Color(0x66FFFFFF),
                primaryContainer = Color(0x44FF62D8),
                onPrimaryContainer = Color(0xFFFFD7F5)
            )
        ) {
            CompositionLocalProvider(LocalContentColor provides Color(0xFFF7F1FF)) {
                SettingsPager(
                    pagerState = pagerState,
                    contentPadding = contentPadding,
                    refreshDataTrigger = state.showSettingsResetDialog,
                    modifier = Modifier
                        .hazeSource(navigationHazeState)
                        .hazeSource(localHazeState)
                )
            }
        }

        SettingsTopAppBar(
            localHazeState = localHazeState,
            pagerState = pagerState,
            resetSettingsDialogClicked = resetSettingsDialogClicked,
            modifier = Modifier.onGloballyPositioned {
                with(localDensity) { topAppBarHeight = it.size.height.toDp() }
            },
        )
    }

    if (state.showSettingsResetDialog) {
        ResetSettingsDialog(
            toggleSettingsResetDialog = resetSettingsDialogClicked,
            resetSettings = resetSettings
        )
    }
}

@Composable
private fun SettingsPager(
    pagerState: PagerState,
    contentPadding: PaddingValues,
    refreshDataTrigger: Boolean,
    modifier: Modifier = Modifier
) = HorizontalPager(
    state = pagerState,
    modifier = Modifier
        .fillMaxSize()
        .then(modifier)
) {
    if (LocalInspectionMode.current) return@HorizontalPager

    when (it) {
        0 -> SettingsMouseTab(
            contentPadding = contentPadding,
            refreshDataTrigger = refreshDataTrigger
        )

        else -> SettingsScrollTab(
            contentPadding = contentPadding,
            refreshDataTrigger = refreshDataTrigger
        )
    }
}

@Composable
private fun rememberPagerContentPadding(
    paddingValues: PaddingValues,
    topAppBarHeight: Dp
): PaddingValues {
    val layoutDirection = LocalLayoutDirection.current
    return remember(paddingValues, topAppBarHeight) {
        PaddingValues(
            start = paddingValues.calculateStartPadding(layoutDirection),
            top = topAppBarHeight,
            end = paddingValues.calculateEndPadding(layoutDirection),
            bottom = paddingValues.calculateBottomPadding()
        )
    }
}

@Preview
@Composable
private fun SettingsScreenPreview() {
    AirMouseDevicePreview {
        SettingsScreenContent(
            state = SettingsScreenState(),
            navigationHazeState = rememberHazeState(),
            paddingValues = it
        )
    }
}
