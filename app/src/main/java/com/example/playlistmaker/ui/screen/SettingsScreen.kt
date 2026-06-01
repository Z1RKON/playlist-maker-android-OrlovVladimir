package com.example.playlistmaker.ui.screen

import android.content.ActivityNotFoundException
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.playlistmaker.R
import com.example.playlistmaker.ui.component.SettingsActionItem
import androidx.core.net.toUri
import com.example.playlistmaker.ui.component.Header

@Composable
fun SettingsScreen(
    onBackPressed: () -> Unit,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
) {
    val context = LocalContext.current

    val shareAppText = stringResource(id = R.string.share_app_text)
    val shareAppTitle = stringResource(id = R.string.share_app)
    val supportEmail = stringResource(id = R.string.support_email_address)
    val supportSubject = stringResource(id = R.string.support_email_subject)
    val supportBody = stringResource(id = R.string.support_email_body)
    val noEmailClientText = stringResource(id = R.string.no_email_client)
    val agreementUrl = stringResource(id = R.string.yandex_offer_url)

    val shareApp: () -> Unit = {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareAppText)
        }
        context.startActivity(Intent.createChooser(intent, shareAppTitle))
    }

    val writeToSupport: () -> Unit = {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:".toUri()
            putExtra(Intent.EXTRA_EMAIL, arrayOf(supportEmail))
            putExtra(Intent.EXTRA_SUBJECT, supportSubject)
            putExtra(Intent.EXTRA_TEXT, supportBody)
        }
        try {
            context.startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, noEmailClientText, Toast.LENGTH_LONG).show()
        }
    }

    val openUserAgreement: () -> Unit = {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = agreementUrl.toUri()
        }
        context.startActivity(intent)
    }

    Scaffold(
        topBar = {
            Header(onBackPressed, stringResource(id = R.string.settings))
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(top = 24.dp)
        ) {
            SettingsActionItem(
                text = stringResource(id = R.string.dark_theme),
                onClick = { },
                icon = {
                    Switch(
                        checked = isDarkTheme,
                        onCheckedChange = { isChecked ->
                            onThemeChange(isChecked)
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.primary,
                            checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.48f),
                            uncheckedThumbColor = MaterialTheme.colorScheme.secondary,
                            uncheckedTrackColor = MaterialTheme.colorScheme.surface,
                            uncheckedBorderColor = Color.Transparent,
                            checkedBorderColor = Color.Transparent,
                            uncheckedIconColor = Color.Transparent,
                            checkedIconColor = Color.Transparent
                        ),
                        thumbContent = {},
                        modifier = Modifier
                            .padding(end = 18.dp)
                            .size(24.dp)
                    )
                }
            )

            SettingsActionItem(
                text = stringResource(id = R.string.share_app),
                onClick = shareApp,
                icon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_share),
                        contentDescription = stringResource(id = R.string.share_app),
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .padding(end = 18.dp)
                            .size(24.dp)
                    )
                }
            )

            SettingsActionItem(
                text = stringResource(id = R.string.write_to_support),
                onClick = writeToSupport,
                icon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_support),
                        contentDescription = stringResource(id = R.string.write_to_support),
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .padding(end = 18.dp)
                            .size(24.dp)
                    )
                }
            )

            SettingsActionItem(
                text = stringResource(id = R.string.user_agreement),
                onClick = openUserAgreement,
                icon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_arrow_forward),
                        contentDescription = stringResource(id = R.string.user_agreement),
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .padding(end = 18.dp)
                            .size(24.dp)
                    )
                }
            )
        }
    }
}
