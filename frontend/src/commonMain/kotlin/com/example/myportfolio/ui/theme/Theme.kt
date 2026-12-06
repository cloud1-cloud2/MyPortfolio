
package com.example.myportfolio.ui.theme

import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.runtime.Composable

enum class ThemeMode(
    val storageValue: String,
    val label: String,
    val symbol: String
) {
    SYSTEM(
        storageValue = "system",
        label = "System",
        symbol = "◐"
    ),
    LIGHT(
        storageValue = "light",
        label = "Light",
        symbol = "☀"
    ),
    DARK(
        storageValue = "dark",
        label = "Dark",
        symbol = "☾"
    );

    companion object {
        fun fromStorageValue(value: String?): ThemeMode {
            return entries.firstOrNull {
                it.storageValue == value
            } ?: SYSTEM
        }
    }
}

@Composable
fun MyPortfolioTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    systemDarkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val useDarkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> systemDarkTheme
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = if (useDarkTheme) {
        AppDarkColorScheme
    } else {
        AppLightColorScheme
    }

    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        motionScheme = MotionScheme.expressive(),
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
