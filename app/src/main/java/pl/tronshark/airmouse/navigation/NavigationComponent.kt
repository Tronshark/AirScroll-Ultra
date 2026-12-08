package pl.tronshark.airmouse.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.materials.ExperimentalHazeMaterialsApi
import dev.chrisbanes.haze.rememberHazeState
import pl.tronshark.airmouse.core.common.types.ManualPageType
import pl.tronshark.airmouse.core.ui.theme.AirMouseTheme
import pl.tronshark.airmouse.core.ui.theme.hazeUltraThinSurface
import pl.tronshark.airmouse.screen.home.HomeScreen
import pl.tronshark.airmouse.screen.settings.SettingsScreen

@OptIn(ExperimentalHazeMaterialsApi::class)
@Composable
internal fun AirMouseContent() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = rememberScreen(navBackStackEntry?.destination?.route)

    AirMouseScaffold(
        navController = navController,
        currentScreen = currentScreen,
        showManualPageClicked = { _ -> }
    )
}

@Composable
private fun AirMouseScaffold(
    navController: NavHostController,
    currentScreen: Screen,
    modifier: Modifier = Modifier,
    showManualPageClicked: (ManualPageType) -> Unit,
) {
    val navigationHazeState = rememberHazeState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color(0xFF0A0914),
        bottomBar = {
            AirMouseBottomBar(
                navController = navController,
                currentScreen = currentScreen
            )
        },
        content = { paddingValues ->
            AirMouseNavigation(
                navController = navController,
                paddingValues = paddingValues,
                navigationHazeState = navigationHazeState,
                showManualPageClicked = showManualPageClicked
            )
        }
    )
}

@Composable
private fun AirMouseNavigation(
    navController: NavHostController,
    paddingValues: PaddingValues,
    navigationHazeState: HazeState,
    showManualPageClicked: (ManualPageType) -> Unit,
) = NavHost(
    navController = navController,
    startDestination = Screen.Home,
    enterTransition = { enterAnimation() },
    exitTransition = { exitAnimation() },
    popEnterTransition = { enterAnimation() },
    popExitTransition = { exitAnimation() }
) {
    composable<Screen.Home> {
        HomeScreen(
            paddingValues = paddingValues,
            navigationHazeState = navigationHazeState,
            showManualPageClicked = showManualPageClicked
        )
    }
    composable<Screen.Settings> {
        SettingsScreen(
            paddingValues = paddingValues,
            navigationHazeState = navigationHazeState
        )
    }
}

@Composable
private fun AirMouseBottomBar(
    navController: NavHostController,
    currentScreen: Screen,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(999.dp))
                .background(Color(0xE61E1634))
                .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(999.dp))
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Screen.order.forEach { screen ->
                val selected = screen == currentScreen
                val shape = RoundedCornerShape(999.dp)
                val itemModifier = if (selected) {
                    Modifier
                        .weight(1f)
                        .clip(shape)
                        .background(Brush.horizontalGradient(listOf(Color(0xFFFF62D8), Color(0xFF7B5CFF))))
                        .clickable { navController.navigateTo(screen) }
                        .padding(horizontal = 18.dp, vertical = 14.dp)
                } else {
                    Modifier
                        .weight(1f)
                        .clip(shape)
                        .clickable { navController.navigateTo(screen) }
                        .padding(horizontal = 18.dp, vertical = 14.dp)
                }
                Row(
                    modifier = itemModifier,
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(screen.iconResId),
                        contentDescription = stringResource(screen.titleResId),
                        tint = if (selected) Color.White else Color(0xFFBBAAD6),
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun NavIcon(screen: Screen) = Icon(
    painter = painterResource(screen.iconResId),
    contentDescription = stringResource(screen.titleResId)
)

@Composable
private fun rememberScreen(currentRoute: String?) = remember(currentRoute) {
    Screen.findFromRoute(currentRoute)
}

private fun NavController.navigateTo(screen: Any) = navigate(screen) {
    launchSingleTop = true
    popUpTo(graph.findStartDestination().id) { saveState = true }
    restoreState = true
}

@Composable
@Preview
private fun AirMousePreview() {
    AirMouseTheme {
        AirMouseContent()
    }
}
