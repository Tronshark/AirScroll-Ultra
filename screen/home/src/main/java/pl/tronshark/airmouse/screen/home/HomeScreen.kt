package pl.tronshark.airmouse.screen.home

import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.android.play.core.review.ReviewException
import com.google.android.play.core.review.ReviewManagerFactory
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import pl.tronshark.airmouse.core.common.spen.AppToServiceEvent
import pl.tronshark.airmouse.core.common.spen.AppToServiceEvent.ModeStatus
import pl.tronshark.airmouse.core.common.types.ManualPageType
import pl.tronshark.airmouse.core.common.utils.openAccessibilitySettings
import pl.tronshark.airmouse.core.ui.components.AccessibilitySettingsDialog
import pl.tronshark.airmouse.core.ui.theme.AirMouseDevicePreview
import pl.tronshark.airmouse.screen.home.dialog.DialogFirstRun
import pl.tronshark.airmouse.screen.home.dialog.DialogInfo
import pl.tronshark.airmouse.screen.home.dialog.DialogUnsupportedDevice
import pl.tronshark.airmouse.screen.home.utils.checkNotifications
import pl.tronshark.airmouse.screen.home.utils.getNotificationLauncher
import pl.tronshark.airmouse.core.ui.R as coreR

@Composable
fun HomeScreen(
    paddingValues: PaddingValues,
    navigationHazeState: HazeState,
    showManualPageClicked: (ManualPageType) -> Unit,
    viewModel: HomeScreenViewModel = hiltViewModel()
) {
    val activity = LocalActivity.current
    val lifecycleState by LocalLifecycleOwner.current.lifecycle.currentStateFlow.collectAsState()
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(lifecycleState) {
        viewModel.onViewAction(HomeViewAction.LifecycleEvent(lifecycleState))
    }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            if (event is HomeScreenEvent.TryToShowReviewDialog && activity != null) {
                tryToShowReviewDialog(activity)
            }
        }
    }

    HomeScreenContent(
        state = state,
        navigationHazeState = navigationHazeState,
        paddingValues = paddingValues,
        showManualPageClicked = showManualPageClicked,
        sendEventToService = { viewModel.onViewAction(HomeViewAction.SendEventToService(it)) },
        toggleUnsupportedDeviceDialog = { viewModel.onViewAction(HomeViewAction.ToggleUnsupportedDeviceDialog(it)) },
        toggleFirstRunDialog = { viewModel.onViewAction(HomeViewAction.ToggleFirstRunDialog(it)) }
    )
}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
private fun HomeScreenContent(
    state: HomeScreenState,
    navigationHazeState: HazeState,
    paddingValues: PaddingValues,
    showManualPageClicked: (ManualPageType) -> Unit,
    sendEventToService: (event: AppToServiceEvent.Event) -> Unit = {},
    toggleUnsupportedDeviceDialog: (Boolean) -> Unit,
    toggleFirstRunDialog: (Boolean) -> Unit,
) {
    var showInfoDialog by remember { mutableStateOf(false) }
    var showAccessibilityDialog by remember { mutableStateOf(false) }
    var pendingMode by remember { mutableStateOf(ModeStatus.Mouse) }
    val context = LocalContext.current

    val notificationLauncher = getNotificationLauncher {
        sendEventToService(AppToServiceEvent.Event.Start(pendingMode))
    }

    fun requestStart(mode: ModeStatus) {
        if (mode == ModeStatus.Off) {
            sendEventToService(AppToServiceEvent.Event.Start(ModeStatus.Off))
            return
        }
        if (!state.isAccessibilityEnabled) {
            showAccessibilityDialog = true
            return
        }
        pendingMode = mode
        checkNotifications(context, notificationLauncher) {
            sendEventToService(AppToServiceEvent.Event.Start(mode))
        }
    }

    val bg = Brush.verticalGradient(
        colors = listOf(Color(0xFF17112A), Color(0xFF0A0914), Color(0xFF120D1F))
    )

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .hazeSource(navigationHazeState)
    ) {
        val layoutDirection = LocalLayoutDirection.current
        val contentPadding = PaddingValues(
            start = paddingValues.calculateStartPadding(layoutDirection) + 20.dp,
            end = paddingValues.calculateEndPadding(layoutDirection) + 20.dp,
            top = paddingValues.calculateTopPadding() + 16.dp,
            bottom = paddingValues.calculateBottomPadding() + 20.dp
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            TopBar(onInfoClick = { showInfoDialog = true })

            HeroCard(
                serviceStatus = state.serviceStatus,
                isAccessibilityEnabled = state.isAccessibilityEnabled,
                onToggle = {
                    val target = if (state.serviceStatus == ModeStatus.Off) {
                        if (pendingMode == ModeStatus.Off) ModeStatus.Mouse else pendingMode
                    } else {
                        ModeStatus.Off
                    }
                    requestStart(target)
                }
            )

            ModeChips(
                serviceStatus = state.serviceStatus,
                onSelect = { mode ->
                    pendingMode = mode
                    requestStart(mode)
                }
            )

            StatusTiles(
                isAccessibilityEnabled = state.isAccessibilityEnabled,
                serviceStatus = state.serviceStatus,
                onEnableAccessibility = { showAccessibilityDialog = true }
            )
        }
    }

    if (showInfoDialog) {
        DialogInfo(
            onDismissRequest = { showInfoDialog = false },
            onOpenSetupGuide = { showManualPageClicked(ManualPageType.HowToUse) }
        )
    }

    if (showAccessibilityDialog) {
        AccessibilitySettingsDialog(
            onDismiss = { showAccessibilityDialog = false },
            onConfirm = {
                showAccessibilityDialog = false
                openAccessibilitySettings(context)
            }
        )
    }

    if (state.unsupportedDeviceDialogEnabled) {
        DialogUnsupportedDevice { toggleUnsupportedDeviceDialog(false) }
    }

    if (state.firstRunDialogEnabled) {
        DialogFirstRun(
            onDismiss = { toggleFirstRunDialog(false) },
            onConfirm = { toggleFirstRunDialog(false) }
        )
    }
}

@Composable
private fun TopBar(onInfoClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "SAMSUNG S PEN",
                color = Color(0xFFD6B6FF),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
            Text(
                text = "AirScroll Ultra",
                color = Color(0xFFF7F1FF),
                fontSize = 34.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = (-0.5).sp
            )
        }
        IconButton(
            onClick = onInfoClick,
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color.White.copy(alpha = 0.07f))
                .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(14.dp))
        ) {
            Icon(
                painter = painterResource(coreR.drawable.ic_info),
                contentDescription = "Info and setup guide",
                tint = Color(0xFFEADFFF),
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
private fun HeroCard(
    serviceStatus: ModeStatus,
    isAccessibilityEnabled: Boolean,
    onToggle: () -> Unit,
) {
    val isActive = serviceStatus == ModeStatus.Mouse || serviceStatus == ModeStatus.Scroll
    val isLoading = serviceStatus == ModeStatus.Loading
    val statusLabel = when {
        isLoading -> "Connecting..."
        isActive -> "Active now"
        !isAccessibilityEnabled -> "Setup needed"
        else -> "Ready"
    }
    val statusColor = when {
        isLoading -> Color(0xFFFFD09A)
        isActive -> Color(0xFF9EF2D8)
        !isAccessibilityEnabled -> Color(0xFFFFD09A)
        else -> Color(0xFFDCCFEE)
    }
    val modeLabel = when (serviceStatus) {
        ModeStatus.Mouse -> "Mouse mode"
        ModeStatus.Scroll -> "Scroll mode"
        ModeStatus.Loading -> "Starting..."
        ModeStatus.Off -> "Mouse mode"
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(0x44FF4FD8), Color(0x335A48FF), Color(0x22000000))
                )
            )
            .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(30.dp))
            .padding(22.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Turn air into\na cursor.",
                        color = Color(0xFFF7F1FF),
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Black,
                        lineHeight = 34.sp
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "Use S Pen gestures to control your phone from a distance.",
                        color = Color(0xFFDCCFEE),
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )
                }
                StatusPill(label = statusLabel, color = statusColor)
            }

            Spacer(Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .size(124.dp)
                    .clip(RoundedCornerShape(36.dp))
                    .background(Brush.verticalGradient(listOf(Color(0xFFFF62D8), Color(0xFF7B5CFF))))
                    .clickable(enabled = !isLoading) { onToggle() },
                contentAlignment = Alignment.Center
            ) {
                if (isLoading) {
                    CircularProgressIndicator(color = Color.White, strokeWidth = 3.dp, modifier = Modifier.size(34.dp))
                } else {
                    Icon(
                        painter = painterResource(if (isActive) coreR.drawable.ic_off_mode else coreR.drawable.ic_mouse_mode_filled),
                        contentDescription = if (isActive) "Stop" else "Start",
                        tint = Color.White,
                        modifier = Modifier.size(42.dp)
                    )
                }
            }

            Spacer(Modifier.height(14.dp))
            Text(
                text = if (isActive) "Tap to stop" else "Tap to start",
                color = Color(0xFFF7F1FF),
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = modeLabel,
                color = Color(0xFFCDB9E8),
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
private fun StatusPill(label: String, color: Color) {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(color.copy(alpha = 0.14f))
            .border(1.dp, color.copy(alpha = 0.28f), CircleShape)
            .padding(horizontal = 10.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(Modifier.width(8.dp))
        Text(text = label, color = color, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ModeChips(
    serviceStatus: ModeStatus,
    onSelect: (ModeStatus) -> Unit,
) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
        ModeChip(
            label = "Mouse",
            icon = coreR.drawable.ic_mouse_mode,
            active = serviceStatus == ModeStatus.Mouse,
            modifier = Modifier.weight(1f),
            onClick = { onSelect(ModeStatus.Mouse) }
        )
        ModeChip(
            label = "Scroll",
            icon = coreR.drawable.ic_scroll_mode,
            active = serviceStatus == ModeStatus.Scroll,
            modifier = Modifier.weight(1f),
            onClick = { onSelect(ModeStatus.Scroll) }
        )
        ModeChip(
            label = "Off",
            icon = coreR.drawable.ic_off_mode,
            active = serviceStatus == ModeStatus.Off,
            modifier = Modifier.weight(1f),
            onClick = { onSelect(ModeStatus.Off) }
        )
    }
}

@Composable
private fun ModeChip(
    label: String,
    icon: Int,
    active: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val bg = if (active) Color(0x33FF62D8) else Color.White.copy(alpha = 0.05f)
    val border = if (active) Color(0x88FF62D8) else Color.White.copy(alpha = 0.08f)
    val content = if (active) Color(0xFFFFD7F5) else Color(0xFFEADFFF)

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp, horizontal = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painter = painterResource(icon), contentDescription = null, tint = content, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(label, color = content, fontWeight = FontWeight.Bold, fontSize = 13.sp)
    }
}

@Composable
private fun StatusTiles(
    isAccessibilityEnabled: Boolean,
    serviceStatus: ModeStatus,
    onEnableAccessibility: () -> Unit,
) {
    val sPenLabel = when (serviceStatus) {
        ModeStatus.Mouse, ModeStatus.Scroll, ModeStatus.Loading -> "Connected"
        ModeStatus.Off -> "Ready"
    }
    val sPenColor = if (serviceStatus == ModeStatus.Off) Color(0xFFDCCFEE) else Color(0xFF9EF2D8)

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        InfoTile(
            title = "Accessibility",
            value = if (isAccessibilityEnabled) "Enabled (tap to manage)" else "Tap to enable",
            valueColor = if (isAccessibilityEnabled) Color(0xFF9EF2D8) else Color(0xFFFFD09A),
            subtitle = "Required for cursor/clicks. Some banking apps may require turning this off temporarily.",
            onClick = onEnableAccessibility
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SmallTile(
                modifier = Modifier.weight(1f),
                label = "S Pen",
                value = sPenLabel,
                valueColor = sPenColor
            )
            SmallTile(
                modifier = Modifier.weight(1f),
                label = "Mode",
                value = when (serviceStatus) {
                    ModeStatus.Mouse -> "Mouse"
                    ModeStatus.Scroll -> "Scroll"
                    ModeStatus.Loading -> "Loading"
                    ModeStatus.Off -> "Off"
                },
                valueColor = Color(0xFFF7F1FF)
            )
        }
    }
}

@Composable
private fun InfoTile(
    title: String,
    value: String,
    valueColor: Color,
    subtitle: String,
    onClick: (() -> Unit)? = null,
) {
    val mod = if (onClick != null) {
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(16.dp)
    } else {
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(20.dp))
            .padding(16.dp)
    }
    Row(
        modifier = mod,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color(0xFFF7F1FF), fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = Color(0xFFCDB9E8), fontSize = 12.sp, lineHeight = 17.sp)
        }
        Spacer(Modifier.width(12.dp))
        Text(value, color = valueColor, fontWeight = FontWeight.Bold, fontSize = 13.sp, textAlign = TextAlign.End)
    }
}

@Composable
private fun SmallTile(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    valueColor: Color,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(20.dp))
            .padding(16.dp)
    ) {
        Text(label, color = Color(0xFFCDB9E8), fontSize = 12.sp)
        Spacer(Modifier.height(8.dp))
        Text(value, color = valueColor, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
    }
}

private fun tryToShowReviewDialog(activity: Activity) {
    val manager = ReviewManagerFactory.create(activity)
    val request = manager.requestReviewFlow()
    request.addOnCompleteListener { task ->
        if (task.isSuccessful) {
            manager.launchReviewFlow(activity, task.result)
        } else {
            @Suppress("UNCHECKED_CAST")
            Log.e("HomeScreen", "tryToShowReviewDialog", (task.exception as? ReviewException))
        }
    }
}

@Composable
@Preview
private fun HomeScreenPreview() {
    AirMouseDevicePreview {
        HomeScreenContent(
            state = HomeScreenState(isAccessibilityEnabled = true, serviceStatus = ModeStatus.Mouse),
            navigationHazeState = rememberHazeState(),
            paddingValues = it,
            showManualPageClicked = {},
            toggleUnsupportedDeviceDialog = {},
            toggleFirstRunDialog = {}
        )
    }
}
