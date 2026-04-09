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
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.englishquest.BuildConfig
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.data.MusicManager
import com.nishaantech.englishquest.data.ParentGate
import com.nishaantech.englishquest.data.SoundSettings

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

    var isParentUnlocked by remember { mutableStateOf(ParentGate.isUnlocked()) }
    var showParentGate by remember { mutableStateOf(false) }
    var showChangePin by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF0D47A1), Color(0xFF1976D2), Color(0xFF42A5F5))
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

            SectionTitle(text = stringResource(R.string.settings_parent_settings))
            Spacer(Modifier.height(10.dp))

            if (!isParentUnlocked) {
                PrimaryPillButton(
                    icon = Icons.Filled.Lock,
                    text = stringResource(R.string.settings_unlock_parent_settings),
                    onClick = { showParentGate = true }
                )

                Spacer(Modifier.height(10.dp))
                LockedHintCard(text = stringResource(R.string.settings_parent_locked_hint))
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    InfoCard(
                        icon = Icons.Filled.Lock,
                        title = stringResource(R.string.settings_change_pin),
                        subtitle = stringResource(R.string.settings_change_pin_sub),
                        onClick = { showChangePin = true }
                    )
                }
                Spacer(Modifier.height(10.dp))
                InfoCard(
                    icon = Icons.Filled.Lock,
                    title = stringResource(R.string.settings_lock_now),
                    subtitle = stringResource(R.string.settings_lock_now_sub),
                    onClick = {
                        ParentGate.lock()
                        isParentUnlocked = false
                    }
                )
            }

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

        if (showParentGate) {
            ParentGateDialog(
                hasPin = ParentGate.hasPin,
                onDismiss = { showParentGate = false },
                onUnlocked = {
                    isParentUnlocked = true
                    showParentGate = false
                    if (SoundSettings.isHapticsEnabled) haptics.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
                }
            )
        }

        if (showChangePin) {
            ChangePinDialog(
                onDismiss = { showChangePin = false },
                onChanged = {
                    showChangePin = false
                    isParentUnlocked = true
                    if (SoundSettings.isHapticsEnabled) haptics.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
                }
            )
        }
    }
}

@Composable
private fun LockedHintCard(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White.copy(0.14f), RoundedCornerShape(18.dp))
            .border(1.dp, Color.White.copy(0.20f), RoundedCornerShape(18.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Text(text, color = Color.White.copy(0.80f), fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun ParentGateDialog(
    hasPin: Boolean,
    onDismiss: () -> Unit,
    onUnlocked: () -> Unit
) {
    var pin by remember { mutableStateOf("") }
    var pin2 by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    val title = if (hasPin) stringResource(R.string.settings_parent_enter_pin) else stringResource(R.string.settings_parent_set_pin)
    val hint = stringResource(R.string.settings_parent_set_pin_hint)
    val pinLabel = stringResource(R.string.settings_parent_pin)
    val pinConfirmLabel = stringResource(R.string.settings_parent_pin_confirm)
    val errLen = stringResource(R.string.settings_parent_pin_error_length)
    val errMatch = stringResource(R.string.settings_parent_pin_error_match)
    val errWrong = stringResource(R.string.settings_parent_pin_error_wrong)
    val unlockLabel = stringResource(R.string.settings_unlock)
    val cancelLabel = stringResource(R.string.cancel)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.ExtraBold
            )
        },
        text = {
            Column {
                if (!hasPin) {
                    Text(hint)
                    Spacer(Modifier.height(10.dp))
                }

                OutlinedTextField(
                    value = pin,
                    onValueChange = { v -> pin = v.filter { it.isDigit() }.take(4) },
                    label = { Text(pinLabel) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    visualTransformation = PasswordVisualTransformation()
                )

                if (!hasPin) {
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(
                        value = pin2,
                        onValueChange = { v -> pin2 = v.filter { it.isDigit() }.take(4) },
                        label = { Text(pinConfirmLabel) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        visualTransformation = PasswordVisualTransformation()
                    )
                }

                if (error != null) {
                    Spacer(Modifier.height(10.dp))
                    Text(error!!, color = Color(0xFFFFCDD2), fontWeight = FontWeight.Bold)
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    error = null
                    if (pin.length != 4) {
                        error = errLen
                        return@TextButton
                    }

                    if (!hasPin) {
                        if (pin != pin2) {
                            error = errMatch
                            return@TextButton
                        }
                        ParentGate.setPin(pin)
                        onUnlocked()
                    } else {
                        val ok = ParentGate.tryUnlock(pin)
                        if (ok) onUnlocked() else error = errWrong
                    }
                }
            ) { Text(unlockLabel) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(cancelLabel) }
        }
    )
}

@Composable
private fun ChangePinDialog(
    onDismiss: () -> Unit,
    onChanged: () -> Unit
) {
    var pin by remember { mutableStateOf("") }
    var pin2 by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    val changePinTitle = stringResource(R.string.settings_change_pin)
    val pinLabel = stringResource(R.string.settings_parent_pin)
    val pinConfirmLabel = stringResource(R.string.settings_parent_pin_confirm)
    val errLen = stringResource(R.string.settings_parent_pin_error_length)
    val errMatch = stringResource(R.string.settings_parent_pin_error_match)
    val saveLabel = stringResource(R.string.save)
    val cancelLabel = stringResource(R.string.cancel)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(changePinTitle, fontWeight = FontWeight.ExtraBold) },
        text = {
            Column {
                OutlinedTextField(
                    value = pin,
                    onValueChange = { v -> pin = v.filter { it.isDigit() }.take(4) },
                    label = { Text(pinLabel) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    visualTransformation = PasswordVisualTransformation()
                )
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = pin2,
                    onValueChange = { v -> pin2 = v.filter { it.isDigit() }.take(4) },
                    label = { Text(pinConfirmLabel) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    visualTransformation = PasswordVisualTransformation()
                )

                if (error != null) {
                    Spacer(Modifier.height(10.dp))
                    Text(error!!, color = Color(0xFFFFCDD2), fontWeight = FontWeight.Bold)
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    error = null
                    if (pin.length != 4) {
                        error = errLen
                        return@TextButton
                    }
                    if (pin != pin2) {
                        error = errMatch
                        return@TextButton
                    }
                    ParentGate.setPin(pin)
                    onChanged()
                }
            ) { Text(saveLabel) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(cancelLabel) }
        }
    )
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
            .background(Color(0xFF1A1E5A).copy(alpha = 0.55f), RoundedCornerShape(18.dp))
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
                checkedTrackColor = Color(0xFF4CAF50),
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
            .background(Brush.verticalGradient(listOf(Color(0xFF6EE27A), Color(0xFF2E7D32))), RoundedCornerShape(28.dp))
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
            .background(Color(0xFF1A1E5A).copy(alpha = 0.42f), RoundedCornerShape(18.dp))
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

