package pl.tronshark.airmouse.main

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import dagger.hilt.android.AndroidEntryPoint
import pl.tronshark.airmouse.core.common.notifications.NotificationsManager
import pl.tronshark.airmouse.core.common.spen.AppToServiceEvent
import pl.tronshark.airmouse.core.common.spen.SPenManager
import pl.tronshark.airmouse.core.ui.theme.AirMouseTheme
import pl.tronshark.airmouse.navigation.AirMouseContent
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var sPenManager: SPenManager

    @Inject
    lateinit var notificationsManager: NotificationsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreenHelper = SplashScreenHelper(this, installSplashScreen(), savedInstanceState == null)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AppContent() }
        splashScreenHelper.startExitAnimation()
        notificationsManager.createNotificationChannels(this)
    }

    override fun onDestroy() {
        Log.d(TAG, "onDestroy")
        // Don't stop the S Pen / mouse mode when the Activity is closed.
        // The feature is delivered by the AccessibilityService and should keep
        // running in the background until the user stops it (notification/UI).
        super.onDestroy()
    }

    companion object {
        private const val TAG = "MainActivity"
    }
}

@Composable
fun AppContent() {
    AirMouseTheme {
        AirMouseContent()
    }
}
