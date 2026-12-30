package com.naveen.nexusai.ui.settings

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.naveen.nexusai.BuildConfig
import com.naveen.nexusai.R
import com.naveen.nexusai.ui.components.GlassCard
import com.naveen.nexusai.ui.components.GlassIconButton
import com.naveen.nexusai.ui.theme.NexusTheme

/** Settings → About: what the app is, how data is handled, and credit for the code it is built on. */
@Composable
fun AboutProfileScreen(onBack: () -> Unit) {
    val ext = NexusTheme.extended
    LazyColumn(
        Modifier.fillMaxSize().statusBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Row(Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                GlassIconButton(Icons.Rounded.ArrowBack, onBack, size = 44.dp, shape = CircleShape, contentDescription = "Back")
                Spacer(Modifier.width(12.dp))
                Text("About Naveen Nexus AI", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
            }
        }
        item {
            GlassCard(Modifier.fillMaxWidth(), cornerRadius = 26.dp, glow = false, contentPadding = PaddingValues(20.dp)) {
                Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(painterResource(R.drawable.ic_nexus_mark), contentDescription = null, modifier = Modifier.size(112.dp))
                    Spacer(Modifier.height(14.dp))
                    Text("Naveen Nexus AI", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
                    Text("Naveen’s Personal AI Agent", style = MaterialTheme.typography.bodyMedium, color = ext.textSecondary)
                    Text("Version ${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.bodySmall, color = ext.textSecondary)
                }
            }
        }
        item { DocCard(Icons.Rounded.Lock, "Privacy", "Where your data goes", true, PRIVACY) }
        item { DocCard(Icons.Rounded.Info, "Credits", "Code and fonts this app is built on", false, CREDITS) }
    }
}

/** One expandable document card: bullets ("- "), sub-headers ("# ") and paragraphs. */
@Composable
private fun DocCard(icon: ImageVector, title: String, subtitle: String, initiallyOpen: Boolean, lines: List<String>) {
    val ext = NexusTheme.extended
    var open by remember { mutableStateOf(initiallyOpen) }
    GlassCard(Modifier.fillMaxWidth(), cornerRadius = 22.dp, glow = false, contentPadding = PaddingValues(0.dp)) {
        Row(
            Modifier.fillMaxWidth().clickable { open = !open }.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.size(36.dp).clip(CircleShape).background(ext.accent.copy(alpha = 0.12f)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = ext.accent, modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = ext.textSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Icon(if (open) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore, if (open) "Collapse" else "Expand", tint = ext.textSecondary)
        }
        AnimatedVisibility(visible = open, enter = fadeIn() + expandVertically(), exit = fadeOut() + shrinkVertically()) {
            Column {
                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))
                Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    lines.forEach { line ->
                        val l = line.trim()
                        when {
                            l.startsWith("# ") -> Text(l.removePrefix("# "), style = MaterialTheme.typography.labelLarge, color = ext.accentAlt, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 6.dp))
                            l.startsWith("- ") -> DocBullet(l.removePrefix("- "))
                            l.startsWith("> ") -> Text(l.removePrefix("> "), style = MaterialTheme.typography.bodySmall, color = ext.textPrimary, fontFamily = FontFamily.Monospace, modifier = Modifier.padding(start = 10.dp))
                            else -> Text(l, style = MaterialTheme.typography.bodySmall, color = ext.textSecondary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DocBullet(text: String) {
    val ext = NexusTheme.extended
    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
        Box(Modifier.padding(top = 6.dp).size(6.dp).clip(CircleShape).background(ext.accentAlt))
        Spacer(Modifier.width(10.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = ext.textSecondary)
    }
}

private val PRIVACY = listOf(
    "- Keys, chats and memory are stored on this phone. API keys are encrypted with Android Keystore.",
    "- What you say or type is sent to the AI provider you configure, under that provider's terms.",
    "- Features you switch on (web search, weather, online voices) contact their own services.",
    "- Screen reading needs the Accessibility service (full edition), which you can turn off at any time.",
    "- Privacy policy: " + BuildConfig.PRIVACY_POLICY_URL,
)

private val CREDITS = listOf(
    "- Built on VeloxAI by TribhujBhai: github.com/memevaiya2O/VeloxAI",
    "- Plus Jakarta Sans font, SIL Open Font License 1.1.",
)
