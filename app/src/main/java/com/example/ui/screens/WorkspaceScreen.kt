package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Difference
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.TimecycleUiState
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.ElevatedControl
import com.example.ui.theme.EmeraldLive
import com.example.ui.theme.GunmetalCard
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PacificCyan
import com.example.ui.theme.SunsetAmber
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun WorkspaceScreen(
    state: TimecycleUiState,
    onOpenXml: () -> Unit,
    onExportXml: () -> Unit,
    onBackupXml: () -> Unit,
    onRestoreOriginal: () -> Unit,
    onToggleUnitMode: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showAllDiffs by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Active File Card + SAF Actions
        item(key = "file_card") {
            Surface(
                color = GunmetalCard,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, HairlineBorder.copy(alpha = 0.8f)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = state.filename,
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = JetBrainsMonoFamily),
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "<${state.rootTagName}> • ${state.totalCount} parameter • ${state.colorGroups.size} grup RGB",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                            )
                        }
                        Surface(
                            color = if (state.isTemplate) PacificCyan.copy(alpha = 0.16f) else EmeraldLive.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(8.dp),
                        ) {
                            Text(
                                text = if (state.isTemplate) "TEMPLATE" else "XML ASLI",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (state.isTemplate) PacificCyan else EmeraldLive,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Button(
                            onClick = onOpenXml,
                            colors = ButtonDefaults.buttonColors(containerColor = SunsetAmber, contentColor = ObsidianBg),
                            modifier = Modifier.weight(1f).testTag("open_xml_button"),
                        ) {
                            Icon(Icons.Filled.FolderOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                            Text(" Buka XML")
                        }
                        Button(
                            onClick = onExportXml,
                            colors = ButtonDefaults.buttonColors(containerColor = PacificCyan, contentColor = ObsidianBg),
                            modifier = Modifier.weight(1f).testTag("export_xml_button"),
                        ) {
                            Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(18.dp))
                            Text(" Ekspor")
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        OutlinedButton(
                            onClick = onBackupXml,
                            modifier = Modifier.weight(1f).testTag("backup_xml_button"),
                        ) {
                            Icon(Icons.Filled.Backup, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text(" Backup Asli")
                        }
                        OutlinedButton(
                            onClick = onRestoreOriginal,
                            enabled = state.modifiedCount > 0,
                            modifier = Modifier.weight(1f).testTag("restore_original_button"),
                        ) {
                            Icon(Icons.Filled.Restore, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text(" Pulihkan")
                        }
                    }
                }
            }
        }

        // Diff Summary Card
        item(key = "diff_card") {
            Surface(
                color = GunmetalCard,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, HairlineBorder.copy(alpha = 0.8f)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(Icons.Filled.Difference, contentDescription = null, tint = SunsetAmber, modifier = Modifier.size(18.dp))
                            Text("Ringkasan Perubahan", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        }
                        Text(
                            text = "${state.diffEntries.size} diubah",
                            style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                            color = if (state.diffEntries.isNotEmpty()) SunsetAmber else EmeraldLive,
                        )
                    }

                    if (state.diffEntries.isEmpty()) {
                        Text(
                            text = "Belum ada perubahan dibanding file awal. Edit warna atau parameter untuk melihat diff di sini.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                        )
                    } else {
                        val visibleDiffs = if (showAllDiffs) state.diffEntries else state.diffEntries.take(5)
                        visibleDiffs.forEachIndexed { idx, entry ->
                            if (idx > 0) HorizontalDivider(color = HairlineBorder.copy(alpha = 0.5f))
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = entry.tagName,
                                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                                    color = SunsetAmber,
                                )
                                Text(
                                    text = "- ${entry.beforeRaw}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = CoralAlert,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "+ ${entry.afterRaw}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = EmeraldLive,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                        if (state.diffEntries.size > 5) {
                            OutlinedButton(
                                onClick = { showAllDiffs = !showAllDiffs },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(if (showAllDiffs) "Tampilkan Ringkas" else "Lihat Semua (${state.diffEntries.size})")
                            }
                        }
                    }
                }
            }
        }

        // Settings Card
        item(key = "settings_card") {
            Surface(
                color = GunmetalCard,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, HairlineBorder.copy(alpha = 0.8f)),
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.Settings, contentDescription = null, tint = PacificCyan, modifier = Modifier.size(18.dp))
                        Text("Preferensi Editor", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Format RGB 0–255", style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                            Text(
                                text = "Matikan untuk menampilkan nilai desimal 0.00–1.00 (HDR)",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                            )
                        }
                        Switch(
                            checked = state.useByteRgbMode,
                            onCheckedChange = { onToggleUnitMode() },
                        )
                    }
                }
            }
        }

        // GitHub CI/CD Workflow Summary Card
        item(key = "github_cicd_card") {
            Surface(
                color = GunmetalCard,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, PacificCyan.copy(alpha = 0.45f)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(Icons.Filled.Code, contentDescription = null, tint = PacificCyan, modifier = Modifier.size(20.dp))
                        Column {
                            Text("GitHub Actions CI/CD", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                            Text(
                                text = "Workflow build & deployment otomatis tersedia di repo",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                            )
                        }
                    }

                    PipelineRow("CI Build & Test", ".github/workflows/android-ci.yml", "JDK 21 • SDK 37")
                    PipelineRow("Release & Deploy", ".github/workflows/android-release.yml", "Tag v* • APK & AAB")
                    PipelineRow("Panduan Setup", "docs/GITHUB_CICD_GUIDE.md", "Secrets & Keystore")

                    Surface(
                        color = ElevatedControl,
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = "GitHub Secrets untuk Release Signing:",
                                style = MaterialTheme.typography.labelSmall,
                                color = SunsetAmber,
                            )
                            Text(
                                text = "KEYSTORE_BASE64\nSTORE_PASSWORD\nKEY_PASSWORD",
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = TextPrimary,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PipelineRow(title: String, path: String, badge: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(ElevatedControl.copy(alpha = 0.7f))
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = EmeraldLive, modifier = Modifier.size(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Text(
                text = path,
                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFamily),
                color = TextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Surface(
            color = PacificCyan.copy(alpha = 0.14f),
            shape = RoundedCornerShape(6.dp),
        ) {
            Text(
                text = badge,
                style = MaterialTheme.typography.labelSmall,
                color = PacificCyan,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
            )
        }
    }
}
