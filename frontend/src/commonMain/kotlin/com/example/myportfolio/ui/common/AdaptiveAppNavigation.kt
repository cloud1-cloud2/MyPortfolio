package com.example.myportfolio.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass

data class AppNavigationItem(
    val key: String,
    val label: String,
    val icon: @Composable () -> Unit,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AdaptiveAppNavigation(
    items: List<AppNavigationItem>,
    selectedKey: String?,
    modifier: Modifier = Modifier,
    headerContent: @Composable () -> Unit = {},
    footerContent: @Composable () -> Unit = {},
    content: @Composable () -> Unit
) {
    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass

    val isExpanded = windowSizeClass.isWidthAtLeastBreakpoint(
        WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND
    )
    val isMedium = windowSizeClass.isWidthAtLeastBreakpoint(
        WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND
    )

    when {
        items.isEmpty() -> {
            androidx.compose.foundation.layout.Box(
                modifier = modifier.fillMaxSize()
            ) {
                content()
            }
        }

        isExpanded -> {
            PermanentNavigationDrawer(
                modifier = modifier,
                drawerContent = {
                    PermanentDrawerSheet(
                        modifier = Modifier.width(288.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(
                                    horizontal = 16.dp,
                                    vertical = 24.dp
                                ),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            headerContent()

                            Column(
                                modifier = Modifier.padding(top = 28.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                items.forEach { item ->
                                    NavigationDrawerItem(
                                        label = { Text(item.label) },
                                        selected = item.key == selectedKey,
                                        onClick = item.onClick,
                                        icon = item.icon
                                    )
                                }
                            }

                            Spacer(Modifier.weight(1f))

                            footerContent()
                        }
                    }
                },
                content = content
            )
        }

        isMedium -> {
            Row(
                modifier = modifier.fillMaxSize()
            ) {
                NavigationRail(
                    header = {
                        headerContent()
                    },
                    modifier = Modifier
                ) {
                    items.forEach { item ->
                        NavigationRailItem(
                            selected = item.key == selectedKey,
                            onClick = item.onClick,
                            icon = item.icon,
                            label = { Text(item.label) },
                            alwaysShowLabel = true
                        )
                    }

                    Spacer(Modifier.weight(1f))

                    footerContent()
                }

                content()
            }
        }

        else -> {
            Scaffold(
                modifier = modifier,
                bottomBar = {
                    NavigationBar {
                        items.forEach { item ->
                            NavigationBarItem(
                                selected = item.key == selectedKey,
                                onClick = item.onClick,
                                icon = item.icon,
                                label = { Text(item.label) },
                                alwaysShowLabel = true
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 16.dp,
                                vertical = 12.dp
                            ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        headerContent()
                        footerContent()
                    }

                    content()
                }
            }
        }
    }
}
