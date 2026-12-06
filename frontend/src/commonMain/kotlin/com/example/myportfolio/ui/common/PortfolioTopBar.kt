
package com.example.myportfolio.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myportfolio.ui.theme.ThemeMode

@Composable
fun PortfolioTopBar(
    onHome: () -> Unit,
    onArticles: () -> Unit,
    onProjects: () -> Unit,
    onAdmin: () -> Unit,
    selectedSection: String?,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth()
    ) {
        val compact = maxWidth < 1080.dp
        val ink = MaterialTheme.colorScheme.onSurface
        val outline = MaterialTheme.colorScheme.outlineVariant
        val shape = RoundedCornerShape(22.dp)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 4.dp, bottom = 4.dp)
        ) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .offset(x = 4.dp, y = 4.dp)
                    .background(
                        ink.copy(alpha = 0.12f),
                        shape
                    )
            )

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        BorderStroke(1.5.dp, outline),
                        shape
                    ),
                shape = shape,
                color = MaterialTheme.colorScheme.surface
            ) {
                if (compact) {
                    Column(
                        modifier = Modifier.padding(
                            horizontal = 16.dp,
                            vertical = 12.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Brand(onClick = onHome)

                            Spacer(Modifier.weight(1f))

                            ThemeModeControl(
                                themeMode = themeMode,
                                onThemeModeChange = onThemeModeChange
                            )

                            AdminAction(onClick = onAdmin)
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            PublicNavigationGroup(
                                selectedSection = selectedSection,
                                onHome = onHome,
                                onArticles = onArticles,
                                onProjects = onProjects
                            )
                        }
                    }
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 20.dp,
                                vertical = 10.dp
                            ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Brand(onClick = onHome)

                        Spacer(Modifier.weight(1f))

                        PublicNavigationGroup(
                            selectedSection = selectedSection,
                            onHome = onHome,
                            onArticles = onArticles,
                            onProjects = onProjects
                        )

                        Spacer(Modifier.weight(1f))

                        ThemeModeControl(
                            themeMode = themeMode,
                            onThemeModeChange = onThemeModeChange
                        )

                        AdminAction(onClick = onAdmin)
                    }
                }
            }
        }
    }
}

@Composable
private fun PublicNavigationGroup(
    selectedSection: String?,
    onHome: () -> Unit,
    onArticles: () -> Unit,
    onProjects: () -> Unit
) {
    ButtonGroup(
        overflowIndicator = { menuState ->
            ButtonGroupDefaults.OverflowIndicator(
                menuState = menuState
            )
        }
    ) {
        toggleableItem(
            checked = selectedSection == "home",
            label = "Home",
            onCheckedChange = { checked ->
                if (checked) onHome()
            }
        )

        toggleableItem(
            checked = selectedSection == "articles",
            label = "Articles",
            onCheckedChange = { checked ->
                if (checked) onArticles()
            }
        )

        toggleableItem(
            checked = selectedSection == "projects",
            label = "Projects",
            onCheckedChange = { checked ->
                if (checked) onProjects()
            }
        )
    }
}

@Composable
private fun ThemeModeControl(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    var expanded by remember {
        mutableStateOf(false)
    }

    Box {
        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surfaceVariant,
            border = BorderStroke(
                1.dp,
                MaterialTheme.colorScheme.outlineVariant
            )
        ) {
            IconButton(
                onClick = {
                    expanded = true
                },
                modifier = Modifier.size(40.dp)
            ) {
                Text(
                    text = themeMode.symbol,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {
            ThemeMode.entries.forEach { mode ->
                DropdownMenuItem(
                    text = {
                        Text(mode.label)
                    },
                    leadingIcon = {
                        Text(mode.symbol)
                    },
                    trailingIcon = if (themeMode == mode) {
                        {
                            Text("✓")
                        }
                    } else {
                        null
                    },
                    onClick = {
                        onThemeModeChange(mode)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun Brand(
    onClick: () -> Unit
) {
    val ink = MaterialTheme.colorScheme.onSurface
    val shape = RoundedCornerShape(11.dp)

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .background(
                    MaterialTheme.colorScheme.secondaryContainer,
                    shape
                )
                .border(
                    BorderStroke(
                        1.5.dp,
                        MaterialTheme.colorScheme.outline
                    ),
                    shape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "M",
                fontWeight = FontWeight.Black,
                color = ink
            )
        }

        Text(
            text = "MYPORTFOLIO",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Black,
            color = ink
        )
    }
}

@Composable
private fun AdminAction(
    onClick: () -> Unit
) {
    val ink = MaterialTheme.colorScheme.onSurface
    val shape = RoundedCornerShape(13.dp)

    Surface(
        onClick = onClick,
        modifier = Modifier
            .height(40.dp)
            .border(
                BorderStroke(
                    1.5.dp,
                    MaterialTheme.colorScheme.outline
                ),
                shape
            ),
        shape = shape,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = ink
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "ADMIN ↗",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
