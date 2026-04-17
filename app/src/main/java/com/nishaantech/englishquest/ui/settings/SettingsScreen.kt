package com.nishaantech.englishquest.ui.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.englishquest.BuildConfig
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.data.MusicManager
import com.nishaantech.englishquest.data.SoundSettings
import com.nishaantech.englishquest.ui.theme.OceanDeep
import com.nishaantech.englishquest.ui.theme.SkyBlue
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.CoralRed

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onOpenPrivacyPolicy: () -> Unit
) {
    val ctx = LocalContext.current
    val haptics = LocalHapticFeedback.current
    val contactEmail = stringResource(R.string.settings_contact_email)

    var sfxOn by remember { mutableStateOf(SoundSettings.isSfxEnabled) }
    var musicOn by remember { mutableStateOf(SoundSettings.isMusicEnabled) }
    var hapticOn by remember { mutableStateOf(SoundSettings.isHapticsEnabled) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(OceanDeep, SkyBlue, Color(0xFF42A5F5))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 14.dp)
        ) {
            SettingsTopBar(onBack = onBack)

            Spacer(Modifier.height(16.dp))

            SectionTitle(text = stringResource(R.string.settings_sound_haptics))
            Spacer(Modifier.height(10.dp))

            ToggleCard(
                icon = Icons.AutoMirrored.Filled.VolumeUp,
                title = stringResource(R.string.settings_sound_effects),
                checked = sfxOn,
                onCheckedChange = { next ->
                    sfxOn = next
                    SoundSettings.isSfxEnabled = next
                    if (SoundSettings.isHapticsEnabled) haptics.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
                }
            )

            Spacer(Modifier.height(10.dp))

            ToggleCard(
                icon = Icons.Filled.MusicNote,
                title = stringResource(R.string.settings_background_music),
                checked = musicOn,
                onCheckedChange = { next ->
                    musicOn = next
                    SoundSettings.isMusicEnabled = next
                    if (next) MusicManager.start() else MusicManager.stop()
                    if (SoundSettings.isHapticsEnabled) haptics.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
                }
            )

            Spacer(Modifier.height(10.dp))

            ToggleCard(
                icon = Icons.Filled.Vibration,
                title = stringResource(R.string.settings_haptic_feedback),
                checked = hapticOn,
                onCheckedChange = { next ->
                    hapticOn = next
                    SoundSettings.isHapticsEnabled = next
                    if (next) haptics.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
                }
            )

            Spacer(Modifier.height(22.dp))

            SectionTitle(text = stringResource(R.string.settings_about))
            Spacer(Modifier.height(10.dp))

            InfoCard(
                icon = Icons.Filled.Info,
                title = stringResource(R.string.settings_app_version),
                subtitle = "${stringResource(R.string.app_name)} v${BuildConfig.VERSION_NAME}"
            )
            Spacer(Modifier.height(10.dp))
            InfoCard(
                icon = Icons.Filled.Policy,
                title = stringResource(R.string.settings_privacy_policy),
                subtitle = stringResource(R.string.settings_privacy_policy_sub),
                onClick = onOpenPrivacyPolicy
            )
            Spacer(Modifier.height(10.dp))
            InfoCard(
                icon = Icons.Filled.Email,
                title = stringResource(R.string.settings_contact_us),
                subtitle = contactEmail,
                onClick = {
                    val intent = Intent(Intent.ACTION_SENDTO).apply {
                        data = Uri.parse("mailto:$contactEmail")
                    }
                    ctx.startActivity(intent)
                }
            )

            Spacer(Modifier.height(18.dp))
        }
    }
}

@Composable
private fun SettingsTopBar(onBack: () -> Unit) {
    val backCd = stringResource(R.string.cd_back)
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .background(Color.White.copy(0.12f), CircleShape)
                .border(1.5.dp, Color.White.copy(0.25f), CircleShape)
                .semantics { contentDescription = backCd; role = Role.Button }
                .clickable(onClick = onBack),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = backCd, tint = Color.White, modifier = Modifier.size(26.dp))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Settings, contentDescription = null, tint = Color.White.copy(0.9f))
            Spacer(Modifier.size(8.dp))
            Text(
                text = stringResource(R.string.settings_title),
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )
        }
        Spacer(Modifier.size(52.dp))
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text = text, color = Color.White.copy(0.55f), fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
}

@Composable
private fun ToggleCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(18.dp))
            .border(1.dp, Color.White.copy(0.12f), RoundedCornerShape(18.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(Color.White.copy(0.08f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color.White)
            }
            Spacer(Modifier.size(12.dp))
            Text(title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = GrassGreen,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color.White.copy(0.25f)
            )
        )
    }
}

@Composable
private fun PrimaryPillButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(Brush.verticalGradient(listOf(GrassGreen.copy(alpha = 0.8f), GrassGreen)), RoundedCornerShape(28.dp))
            .border(2.dp, Color.White.copy(0.22f), RoundedCornerShape(28.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = null, tint = Color.White)
        Spacer(Modifier.size(10.dp))
        Text(text = text, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
    }
}

@Composable
private fun InfoCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: (() -> Unit)? = null
) {
    val mod = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(mod)
            .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(18.dp))
            .border(1.dp, Color.White.copy(0.10f), RoundedCornerShape(18.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(Color.White.copy(0.08f), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color.White)
        }
        Spacer(Modifier.size(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text(subtitle, color = Color.White.copy(0.65f), fontSize = 13.sp, fontWeight = FontWeight.Medium)
        }
    }
}

