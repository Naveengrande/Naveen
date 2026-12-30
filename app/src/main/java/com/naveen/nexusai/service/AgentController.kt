package com.naveen.nexusai.service

import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.naveen.nexusai.BuildConfig
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Tiny façade used by the UI to drive the foreground service without knowing its internals.
 */
@Singleton
class AgentController @Inject constructor(
    @ApplicationContext private val context: Context,
    private val state: AgentState,
) {
    fun startAgent() {
        // Play edition has no foreground service: voice is in-app only, started as a plain
        // service while the app is in the foreground. Full edition keeps the FGS.
        runCatching {
            val intent = Intent(context, AgentForegroundService::class.java)
            if (BuildConfig.IS_PLAY) context.startService(intent)
            else ContextCompat.startForegroundService(context, intent)
        }
    }

    fun stopAgent() {
        runCatching { context.stopService(Intent(context, AgentForegroundService::class.java)) }
        state.setRunning(false)
        state.reset()
        state.setStatus("Agent is off")
    }

    fun toggleAgent() = if (state.running.value) stopAgent() else startAgent()

    /** Opens or closes the microphone; starts the agent first if necessary. */
    fun setListening(enabled: Boolean) {
        if (!state.running.value) startAgent()
        runCatching {
            context.startService(
                Intent(context, AgentForegroundService::class.java)
                    .setAction(AgentForegroundService.ACTION_SET_LISTENING)
                    .putExtra(AgentForegroundService.EXTRA_LISTENING, enabled)
            )
        }
    }

    fun toggleListening() = setListening(!state.listening.value)

    /** Brings the app to the front (used by the mascot's "open app" button). */
    fun openApp() {
        runCatching {
            context.startActivity(
                context.packageManager.getLaunchIntentForPackage(context.packageName)!!
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP),
            )
        }
    }
}
