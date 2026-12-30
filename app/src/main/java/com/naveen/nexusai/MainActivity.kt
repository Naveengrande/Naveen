package com.naveen.nexusai

import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import com.naveen.nexusai.data.prefs.ThemeMode
import com.naveen.nexusai.data.prefs.UserPreferences
import com.naveen.nexusai.service.AgentState
import com.naveen.nexusai.ui.navigation.NexusRoot
import com.naveen.nexusai.ui.theme.NexusTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * Single-activity host. Everything (splash, voice dashboard, chat, settings) is Compose.
 * The theme (dark / light / system) follows the user's preference in Settings.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var prefs: UserPreferences
    @Inject lateinit var state: AgentState

    override fun onCreate(savedInstanceState: Bundle?) {
        // Cold-start system splash (dark background + Nexus mark) → hands over to the Compose splash.
        // Guarded: a splash/edge-to-edge failure must never take the whole launch down.
        runCatching { installSplashScreen() }
        super.onCreate(savedInstanceState)
        runCatching { enableEdgeToEdge() }
        // never a black screen: the very first frame already uses the app theme's background
        // (chosen in Settings), not the system night colour, even before Compose draws.
        window.setBackgroundDrawable(ColorDrawable(if (appIsDark()) 0xFF070D1F.toInt() else 0xFFF7F9FC.toInt()))

        setContent {
            val settings by prefs.settings.collectAsState()
            val running by state.running.collectAsState()
            val dark = when (settings.themeMode) {
                ThemeMode.DARK -> true
                ThemeMode.LIGHT -> false
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }
            // Status / navigation bar icons follow the *in-app* theme, not the system theme,
            // so a light lavender UI never ends up with white-on-white bar icons.
            val view = LocalView.current
            if (!view.isInEditMode) {
                SideEffect {
                    val controller = WindowCompat.getInsetsController(window, view)
                    controller.isAppearanceLightStatusBars = !dark
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        controller.isAppearanceLightNavigationBars = !dark
                    }
                    // While the assistant is on, the display stays on – no black screen mid-task.
                    view.keepScreenOn = running
                }
            }
            SideEffect {
                window.setBackgroundDrawable(ColorDrawable(if (dark) 0xFF070D1F.toInt() else 0xFFF7F9FC.toInt()))
            }
            NexusTheme(themeMode = settings.themeMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var consentGiven by remember {
                        mutableStateOf(
                            runCatching {
                                getSharedPreferences("play_consent", MODE_PRIVATE).getBoolean("ai_data_consent", false)
                            }.getOrDefault(false)
                        )
                    }
                    NexusRoot()
                    if (!consentGiven) {
                        AlertDialog(
                            onDismissRequest = {},
                            title = { Text("Before you start") },
                            text = { Text("Naveen Nexus AI sends what you type or say — and, only when a task needs it, relevant context such as contact names, notification text, memories, attachments or approximate location — to the AI provider you configure (for example Google Gemini or your own gateway), under that provider's terms. Speech, web search, weather and online voices may also contact their providers. Nothing is sent until you agree. AI replies can be wrong or offensive; you can report a reply from the chat screen.") },
                            confirmButton = {
                                TextButton(onClick = {
                                    getSharedPreferences("play_consent", MODE_PRIVATE).edit().putBoolean("ai_data_consent", true).apply()
                                    consentGiven = true
                                }) { Text("I agree") }
                            },
                            dismissButton = {
                                TextButton(onClick = {
                                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(BuildConfig.PRIVACY_POLICY_URL)))
                                }) { Text("Privacy policy") }
                            },
                        )
                    }
                }
            }
        }
    }

    /** The theme the app will show on this launch – read synchronously so the first frame is right. */
    private fun appIsDark(): Boolean = runCatching { appIsDarkUnsafe() }.getOrDefault(false)

    private fun appIsDarkUnsafe(): Boolean = when (prefs.settings.value.themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> (resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK) == android.content.res.Configuration.UI_MODE_NIGHT_YES
    }
}
