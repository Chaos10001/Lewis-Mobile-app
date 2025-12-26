package com.example.lewis.ui.screens.dashboard.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lewis.R
import com.example.lewis.ui.theme.LewisTheme

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Account Section
        Text(
            text = "Account",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        SettingsOptionItem(
            title = "Edit Profile",
            iconResId = R.drawable.ic_profile,
            onClick = { /* Navigate to edit profile */ }
        )

        SettingsOptionItem(
            title = "Change Password",
            iconResId = R.drawable.ic_profile, // You'll need to add this icon
            onClick = { /* Navigate to change password */ }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Preferences Section
        Text(
            text = "Preferences",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        val notificationsEnabled = remember { mutableStateOf(true) }
        val darkModeEnabled = remember { mutableStateOf(false) }

        SettingsToggleItem(
            title = "Push Notifications",
            iconResId = R.drawable.ic_profile, // Add this icon
            isChecked = notificationsEnabled.value,
            onCheckedChange = { notificationsEnabled.value = it }
        )

        SettingsToggleItem(
            title = "Dark Mode",
            iconResId = R.drawable.ic_profile, // Add this icon
            isChecked = darkModeEnabled.value,
            onCheckedChange = { darkModeEnabled.value = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Support Section
        Text(
            text = "Support",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        SettingsOptionItem(
            title = "Help Center",
            iconResId = R.drawable.ic_profile, // Add this icon
            onClick = { /* Navigate to help */ }
        )

        SettingsOptionItem(
            title = "Contact Us",
            iconResId = R.drawable.ic_profile, // Add this icon
            onClick = { /* Navigate to contact */ }
        )

        SettingsOptionItem(
            title = "About App",
            iconResId = R.drawable.ic_profile, // Add this icon
            onClick = { /* Navigate to about */ }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Legal Section
        SettingsOptionItem(
            title = "Privacy Policy",
            showIcon = false,
            onClick = { /* Show privacy policy */ }
        )

        SettingsOptionItem(
            title = "Terms of Service",
            showIcon = false,
            onClick = { /* Show terms */ }
        )
    }
}

@Composable
fun SettingsOptionItem(
    title: String,
    iconResId: Int? = null,
    showIcon: Boolean = true,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showIcon && iconResId != null) {
                Icon(
                    painter = painterResource(id = iconResId),
                    contentDescription = title,
                    modifier = Modifier.padding(end = 16.dp)
                )
            }

            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )

            Icon(
                painter = painterResource(id = R.drawable.ic_profile),
                contentDescription = "Navigate",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun SettingsToggleItem(
    title: String,
    iconResId: Int,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = iconResId),
                contentDescription = title,
                modifier = Modifier.padding(end = 16.dp)
            )

            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = isChecked,
                onCheckedChange = onCheckedChange
            )
        }
    }
}

@Preview
@Composable
private fun SettingsScreenPreview() {
    LewisTheme {
        SettingsScreen()
    }
}