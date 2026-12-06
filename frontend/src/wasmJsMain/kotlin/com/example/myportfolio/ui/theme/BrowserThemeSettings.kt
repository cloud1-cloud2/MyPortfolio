
package com.example.myportfolio.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.browser.window

private const val THEME_STORAGE_KEY = "myportfolio_theme_mode"
private const val DARK_MODE_QUERY = "(prefers-color-scheme: dark)"

data class BrowserThemeSettings(
    val mode: ThemeMode,
    val systemDarkTheme: Boolean,
    val onModeChange: (ThemeMode) -> Unit
)

@Composable
fun rememberBrowserThemeSettings(): BrowserThemeSettings {
    var themeMode by remember {
        mutableStateOf(readStoredThemeMode())
    }

    val mediaQuery = remember {
        window.matchMedia(DARK_MODE_QUERY)
    }

    var systemDarkTheme by remember {
        mutableStateOf(mediaQuery.matches)
    }

    // System 模式下，实时响应操作系统的明暗主题变化。
    DisposableEffect(mediaQuery) {
        mediaQuery.onchange = {
            systemDarkTheme = mediaQuery.matches
        }

        onDispose {
            mediaQuery.onchange = null
        }
    }

    val onModeChange: (ThemeMode) -> Unit = { selectedMode ->
        themeMode = selectedMode
        saveThemeMode(selectedMode)
    }

    return BrowserThemeSettings(
        mode = themeMode,
        systemDarkTheme = systemDarkTheme,
        onModeChange = onModeChange
    )
}

private fun readStoredThemeMode(): ThemeMode {
    return try {
        ThemeMode.fromStorageValue(
            window.localStorage.getItem(THEME_STORAGE_KEY)
        )
    } catch (_: Throwable) {
        ThemeMode.SYSTEM
    }
}

private fun saveThemeMode(mode: ThemeMode) {
    try {
        window.localStorage.setItem(
            THEME_STORAGE_KEY,
            mode.storageValue
        )
    } catch (_: Throwable) {
        // 即使浏览器禁用了 localStorage，
        // 当前页面中的主题切换仍然可以正常工作。
    }
}
