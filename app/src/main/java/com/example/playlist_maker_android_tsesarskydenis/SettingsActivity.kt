
package com.example.playlist_maker_android_tsesarskydenis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.example.playlist_maker_android_tsesarskydenis.ui.theme.PlaylistmakerandroidtsesarskydenisTheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.automirrored.filled.Article
import android.content.Context
import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import android.content.ActivityNotFoundException
import android.widget.Toast
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.Dp

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PlaylistmakerandroidtsesarskydenisTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.White
                ) { innerPadding ->
                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        SettingsScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = {
                // Навигацию добавим позже
            }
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
fun SettingsScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        SettingsHeader()

        Spacer(modifier = Modifier.height(24.dp))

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

