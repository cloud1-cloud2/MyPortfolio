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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
fun PortfolioNavigationHeader(
    onHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ink = MaterialTheme.colorScheme.onSurface
    val shape = RoundedCornerShape(11.dp)

    BoxWithConstraints(modifier = modifier) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .clickable(onClick = onHome)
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

            if (this@BoxWithConstraints.maxWidth >= 160.dp) {
                Text(
                    text = "MYPORTFOLIO",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Black,
                    color = ink
                )
            }
        }
    }
}

@Composable
fun PortfolioNavigationActions(
    onAdmin: () -> Unit,
    onSignOut: () -> Unit,
    isAdminMode: Boolean,
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier) {
        if (this@BoxWithConstraints.maxWidth < 150.dp) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ThemeModeControl(
                    themeMode = themeMode,
                    onThemeModeChange = onThemeModeChange
                )

                CompactNavigationAction(
                    label = if (isAdminMode) "↗" else "A",
                    onClick = if (isAdminMode) onSignOut else onAdmin
                )
            }
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ThemeModeControl(
                    themeMode = themeMode,
                    onThemeModeChange = onThemeModeChange
                )

                if (isAdminMode) {
                    TextButton(onClick = onSignOut) {
                        Text("SIGN OUT")
                    }
                } else {
                    AdminAction(onClick = onAdmin)
                }
            }
        }
    }
}

@Composable
private fun ThemeModeControl(
    themeMode: ThemeMode,
    onThemeModeChange: (ThemeMode) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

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
                onClick = { expanded = true },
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
            onDismissRequest = { expanded = false }
        ) {
            ThemeMode.entries.forEach { mode ->
                DropdownMenuItem(
                    text = { Text(mode.label) },
                    leadingIcon = { Text(mode.symbol) },
                    trailingIcon = if (themeMode == mode) {
                        { Text("✓") }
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
private fun CompactNavigationAction(
    label: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
    ) {
        Box(
            modifier = Modifier.size(40.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                fontWeight = FontWeight.Bold
            )
        }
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
        modifier = Modifier.border(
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
            modifier = Modifier.padding(
                horizontal = 14.dp,
                vertical = 10.dp
            ),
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
