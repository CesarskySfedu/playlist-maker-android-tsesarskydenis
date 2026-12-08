package com.example.playlist_maker_android_tsesarskydenis

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri

@Composable
fun SettingsHeader(
    onBackClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = onBackClick
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(R.string.settings_back_description),
                tint = Color.Black
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = stringResource(R.string.settings_screen_title),
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}


@Composable
fun SettingsItem(
    title: String,
    icon: Painter,
    onClick: () -> Unit,
    iconSize: Dp = 24.dp,
    iconTint: Color = Color(0xFFAEAFB4)
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(61.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Normal,
            color = Color.Black
        )

        Box(
            modifier = Modifier.size(28.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = icon,
                contentDescription = null,
                modifier = Modifier.size(iconSize),
                tint = iconTint
            )
        }
    }
}


@Composable
fun PlaylistSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Box(
        modifier = Modifier
            .width(48.dp)
            .height(24.dp)
            .toggleable(
                value = checked,
                role = Role.Switch,
                onValueChange = onCheckedChange
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .background(
                    color = Color(0xFFF0F1F3),
                    shape = RoundedCornerShape(50)
                )
        )

        Box(
            modifier = Modifier
                .align(
                    if (checked) Alignment.CenterEnd
                    else Alignment.CenterStart
                )
                .size(24.dp)
                .background(
                    color = Color(0xFFC7C8CC),
                    shape = RoundedCornerShape(50)
                )
        )
    }
}

@Composable
fun ThemeItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(61.dp)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.settings_dark_theme),
            fontSize = 16.sp,
            color = Color.Black
        )

        PlaylistSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    var isDarkThemeChecked by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        SettingsHeader(onBackClick)

        Spacer(modifier = Modifier.height(24.dp))

        ThemeItem(
            checked = isDarkThemeChecked,
            onCheckedChange = { newValue ->
                isDarkThemeChecked = newValue
            }
        )

        SettingsItem(
            title = stringResource(R.string.settings_share),
            icon = rememberVectorPainter(Icons.Default.Share),
            iconSize = 20.dp,
            onClick = {
                shareApp(context)
            }
        )

        SettingsItem(
            title = stringResource(R.string.settings_support),
            icon = painterResource(R.drawable.ic_support),
            iconSize = 24.dp,
            onClick = {
                contactDevelopers(context)
            }
        )

        SettingsItem(
            title = stringResource(R.string.settings_agreement),
            icon = rememberVectorPainter(Icons.AutoMirrored.Filled.KeyboardArrowRight),
            iconSize = 28.dp,
            onClick = {
                openUserAgreement(context)
            }
        )
    }
}

fun shareApp(context: Context) {
    val shareText = context.getString(R.string.settings_share_message)

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, shareText)
    }

    val chooser = Intent.createChooser(intent, null)
    context.startActivity(chooser)
}


fun contactDevelopers(context: Context) {
    val email = context.getString(R.string.settings_support_email)
    val subject = context.getString(R.string.settings_support_subject)
    val message = context.getString(R.string.settings_support_message)

    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = "mailto:".toUri()
        putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, message)
    }

    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(
            context,
            context.getString(R.string.settings_email_error),
            Toast.LENGTH_SHORT
        ).show()
    }
}

fun openUserAgreement(context: Context) {
    val url = context.getString(R.string.settings_agreement_url)

    val intent = Intent(Intent.ACTION_VIEW).apply {
        data = url.toUri()
    }

    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(
            context,
            context.getString(R.string.settings_agreement_error),
            Toast.LENGTH_SHORT
        ).show()
    }
}