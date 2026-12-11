package com.personal.myportfolio.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.personal.myportfolio.settings.AppPalette
import com.personal.myportfolio.settings.AppearanceMode
import com.personal.myportfolio.settings.AppearanceSettings

private data class PaletteColors(
    val primary: Color,
    val secondary: Color,
    val tertiary: Color
)

private object Palettes {

    val emerald = PaletteColors(
        primary = Color(0xFF006C51),
        secondary = Color(0xFF4C6358),
        tertiary = Color(0xFF3E6373)
    )

    val indigo = PaletteColors(
        primary = Color(0xFF4B57A9),
        secondary = Color(0xFF5C5D72),
        tertiary = Color(0xFF77536D)
    )

    val ocean = PaletteColors(
        primary = Color(0xFF00639B),
        secondary = Color(0xFF51606F),
        tertiary = Color(0xFF67587A)
    )

    val sunset = PaletteColors(
        primary = Color(0xFF9A4522),
        secondary = Color(0xFF77574A),
        tertiary = Color(0xFF6B5E2F)
    )

    val rose = PaletteColors(
        primary = Color(0xFF984061),
        secondary = Color(0xFF75565C),
        tertiary = Color(0xFF7A5633)
    )

    val graphite = PaletteColors(
        primary = Color(0xFF4A4A4A),
        secondary = Color(0xFF5F5E62),
        tertiary = Color(0xFF53606A)
    )
}

@Composable
fun MyPortfolioTheme(
    settings: AppearanceSettings,
    content: @Composable () -> Unit
) {
    val useDarkTheme = when (settings.mode) {
        AppearanceMode.SYSTEM -> isSystemInDarkTheme()
        AppearanceMode.LIGHT -> false
        AppearanceMode.DARK -> true
    }

    val colors = when (settings.palette) {
        AppPalette.EMERALD -> Palettes.emerald
        AppPalette.INDIGO -> Palettes.indigo
        AppPalette.OCEAN -> Palettes.ocean
        AppPalette.SUNSET -> Palettes.sunset
        AppPalette.ROSE -> Palettes.rose
        AppPalette.GRAPHITE -> Palettes.graphite
    }

    val colorScheme = if (useDarkTheme) {
        darkColorScheme(
            primary = colors.primary,
            secondary = colors.secondary,
            tertiary = colors.tertiary
        )
    } else {
        lightColorScheme(
            primary = colors.primary,
            secondary = colors.secondary,
            tertiary = colors.tertiary
        )
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        MaterialTheme(
            colorScheme = colorScheme
        ) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                content = content
            )
        }
    }
}
