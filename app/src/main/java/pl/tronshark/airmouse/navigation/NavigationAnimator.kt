package pl.tronshark.airmouse.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.navigation.NavBackStackEntry

internal fun AnimatedContentTransitionScope<NavBackStackEntry>.enterAnimation(): EnterTransition {
    val goingToSettings = targetState.destination.route?.contains("Settings") == true
    return slideIntoContainer(
        if (goingToSettings) AnimatedContentTransitionScope.SlideDirection.Left
        else AnimatedContentTransitionScope.SlideDirection.Right,
        animationSpec = tween(300)
    )
}

internal fun AnimatedContentTransitionScope<NavBackStackEntry>.exitAnimation(): ExitTransition {
    val goingToSettings = targetState.destination.route?.contains("Settings") == true
    return slideOutOfContainer(
        if (goingToSettings) AnimatedContentTransitionScope.SlideDirection.Left
        else AnimatedContentTransitionScope.SlideDirection.Right,
        animationSpec = tween(300)
    )
}
