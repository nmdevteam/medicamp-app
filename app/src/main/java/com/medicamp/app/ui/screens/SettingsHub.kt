package com.medicamp.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

class SettingsPage(val title: String, val icon: ImageVector, val content: @Composable () -> Unit)

/** One row per page; tapping a row opens that page inside the Settings tab. */
@Composable
fun SettingsHub(
    name: String,
    role: String,
    pages: List<SettingsPage>,
    onOpenProfile: () -> Unit,
    onOpenAbout: () -> Unit
) {
    var open by rememberSaveable { mutableIntStateOf(-1) }
    BackHandler(enabled = open >= 0) { open = -1 }
    val page = pages.getOrNull(open)
    if (page != null) {
        Column(Modifier.fillMaxSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { open = -1 }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Text(page.title, style = MaterialTheme.typography.titleMedium)
            }
            page.content()
        }
        return
    }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        SettingsRow(name, "$role · View profile", Icons.Default.AccountCircle, onOpenProfile)
        Spacer(Modifier.height(4.dp))
        pages.forEachIndexed { index, item -> SettingsRow(item.title, null, item.icon) { open = index } }
        SettingsRow("About", null, Icons.Default.Info, onOpenAbout)
    }
}

@Composable
private fun SettingsRow(title: String, subtitle: String?, icon: ImageVector, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        ListItem(
            headlineContent = { Text(title) },
            supportingContent = subtitle?.let { { Text(it) } },
            leadingContent = { Icon(icon, contentDescription = null) },
            trailingContent = { Icon(Icons.Default.ChevronRight, contentDescription = null) },
            colors = ListItemDefaults.colors(containerColor = androidx.compose.ui.graphics.Color.Transparent)
        )
    }
}
