package com.example.settingsscreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.settingsscreen.ui.theme.SettingsScreenTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SettingsScreenTheme {
                SettingsScreen()
            }
        }
    }
}

@Composable
fun SettingsScreen() {

    var darkMode by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(true) }
    var textSize by remember { mutableFloatStateOf(14f) }
    var keepLoggedIn by remember { mutableStateOf(false) }

    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {

            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )

            SectionHeader("Appearance")

            HorizontalDivider(modifier = Modifier.padding(bottom = 8.dp))

            SettingRow(label = "Dark Mode", supporting = "Use dark theme") {
                Switch(
                    checked = darkMode,
                    onCheckedChange = { darkMode = it }
                )
            }

            SettingRow(
                label = "Text Size",
                supporting = "Current: ${textSize.toInt()}sp"
            ) {
                Slider(
                    value = textSize,
                    onValueChange = { textSize = it },
                    valueRange = 10f..24f,
                    modifier = Modifier.widthIn(max = 140.dp)
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            SectionHeader("General")

            HorizontalDivider(modifier = Modifier.padding(bottom = 8.dp))

            SettingRow(label = "Notifications", supporting = "Enable push notifications") {
                Switch(
                    checked = notifications,
                    onCheckedChange = { notifications = it }
                )
            }

            SettingRow(label = "Stay Logged In", supporting = "Remember me on this device") {
                Checkbox(
                    checked = keepLoggedIn,
                    onCheckedChange = { keepLoggedIn = it }
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    .clickable { }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(16.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(text = "Save Changes", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 4.dp)
    )
}

@Composable
fun SettingRow(
    label: String,
    supporting: String,
    control: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .heightIn(min = 56.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = label, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = supporting,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Box(modifier = Modifier.align(Alignment.CenterVertically)) { control() }
    }
}