package com.personal.myportfolio.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.personal.myportfolio.settings.AppPalette
import com.personal.myportfolio.settings.AppearanceMode
import com.personal.myportfolio.settings.AppearanceSettings

@Composable
fun SettingsScreen(
    settings: AppearanceSettings,
    onAppearanceModeChange: (AppearanceMode) -> Unit,
    onPaletteChange: (AppPalette) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ScreenTitle(
                title = "تنظیمات",
                subtitle = "ظاهر برنامه را مطابق سلیقه خود انتخاب کنید"
            )
        }

        item {
            SectionTitle("حالت نمایش")
        }

        items(AppearanceMode.entries.toList()) { mode ->
            SelectionRow(
                title = mode.persianTitle,
                selected = settings.mode == mode,
                onClick = { onAppearanceModeChange(mode) }
            )
        }

        item {
            HorizontalDivider()
        }

        item {
            SectionTitle("رنگ برنامه")
        }

        items(AppPalette.entries.toList()) { palette ->
            SelectionRow(
                title = palette.persianTitle,
                selected = settings.palette == palette,
                onClick = { onPaletteChange(palette) }
            )
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "تغییرات به‌صورت خودکار ذخیره می‌شوند و پس از بستن برنامه از بین نمی‌روند.",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        item {
            Text(
                text = "نسخه ۰٫۲٫۰ — ساخت آزمایشی",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun SelectionRow(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selected,
                onClick = onClick
            )

            Text(
                text = title,
                modifier = Modifier.padding(start = 8.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
