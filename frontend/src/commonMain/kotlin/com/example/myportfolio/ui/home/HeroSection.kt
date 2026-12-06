
package com.example.myportfolio.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HeroSection(
    onProjectsClick: () -> Unit,
    onArticlesClick: () -> Unit
) {
    val dotColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.10f)

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .drawBehind {
                val spacing = 22.dp.toPx()
                val radius = 1.2.dp.toPx()

                var y = spacing / 2f
                while (y < size.height) {
                    var x = spacing / 2f

                    while (x < size.width) {
                        drawCircle(
                            color = dotColor,
                            radius = radius,
                            center = Offset(x, y)
                        )
                        x += spacing
                    }

                    y += spacing
                }
            }
    ) {
        val availableWidth = this.maxWidth

        when {
            availableWidth >= 1160.dp -> {
                HeroWideLayout(
                    onProjectsClick = onProjectsClick,
                    onArticlesClick = onArticlesClick
                )
            }

            availableWidth >= 720.dp -> {
                HeroMediumLayout(
                    onProjectsClick = onProjectsClick,
                    onArticlesClick = onArticlesClick
                )
            }

            else -> {
                HeroCompactLayout(
                    onProjectsClick = onProjectsClick,
                    onArticlesClick = onArticlesClick
                )
            }
        }
    }
}

@Composable
private fun HeroWideLayout(
    onProjectsClick: () -> Unit,
    onArticlesClick: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PlayfulPanel(
                modifier = Modifier
                    .weight(1.9f)
                    .height(490.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentPadding = 30.dp
            ) {
                HeroIntro(
                    compact = false,
                    onProjectsClick = onProjectsClick,
                    onArticlesClick = onArticlesClick
                )
            }

            PlayfulPanel(
                modifier = Modifier
                    .weight(0.95f)
                    .height(490.dp),
                backgroundColor = MaterialTheme.colorScheme.primary,
                contentPadding = 22.dp
            ) {
                HeroIdentity()
            }

            Column(
                modifier = Modifier
                    .weight(0.95f)
                    .height(490.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                PlayfulPanel(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    backgroundColor = MaterialTheme.colorScheme.tertiary,
                    contentPadding = 22.dp
                ) {
                    CurrentProjectCard()
                }

                PlayfulPanel(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    backgroundColor = MaterialTheme.colorScheme.secondary,
                    contentPadding = 22.dp
                ) {
                    ApproachCard()
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PlayfulPanel(
                modifier = Modifier
                    .weight(1f)
                    .height(178.dp),
                backgroundColor = MaterialTheme.colorScheme.secondaryContainer,
                contentPadding = 22.dp
            ) {
                ProcessCard()
            }

            PlayfulPanel(
                modifier = Modifier
                    .weight(1.2f)
                    .height(178.dp),
                backgroundColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentPadding = 22.dp
            ) {
                PortfolioContentCard()
            }
        }
    }
}

@Composable
private fun HeroMediumLayout(
    onProjectsClick: () -> Unit,
    onArticlesClick: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PlayfulPanel(
                modifier = Modifier
                    .weight(1.25f)
                    .height(450.dp),
                backgroundColor = MaterialTheme.colorScheme.surface,
                contentPadding = 24.dp
            ) {
                HeroIntro(
                    compact = true,
                    onProjectsClick = onProjectsClick,
                    onArticlesClick = onArticlesClick
                )
            }

            PlayfulPanel(
                modifier = Modifier
                    .weight(0.9f)
                    .height(450.dp),
                backgroundColor = MaterialTheme.colorScheme.primary,
                contentPadding = 18.dp
            ) {
                HeroIdentity()
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            PlayfulPanel(
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp),
                backgroundColor = MaterialTheme.colorScheme.tertiary,
                contentPadding = 20.dp
            ) {
                CurrentProjectCard()
            }

            PlayfulPanel(
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp),
                backgroundColor = MaterialTheme.colorScheme.secondary,
                contentPadding = 20.dp
            ) {
                ApproachCard()
            }
        }
    }
}

@Composable
private fun HeroCompactLayout(
    onProjectsClick: () -> Unit,
    onArticlesClick: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        PlayfulPanel(
            modifier = Modifier
                .fillMaxWidth()
                .height(450.dp),
            backgroundColor = MaterialTheme.colorScheme.surface,
            contentPadding = 22.dp
        ) {
            HeroIntro(
                compact = true,
                onProjectsClick = onProjectsClick,
                onArticlesClick = onArticlesClick
            )
        }

        PlayfulPanel(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            backgroundColor = MaterialTheme.colorScheme.primary,
            contentPadding = 20.dp
        ) {
            HeroIdentity()
        }

        PlayfulPanel(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            backgroundColor = MaterialTheme.colorScheme.tertiary,
            contentPadding = 20.dp
        ) {
            CurrentProjectCard()
        }

        PlayfulPanel(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            backgroundColor = MaterialTheme.colorScheme.secondary,
            contentPadding = 20.dp
        ) {
            ApproachCard()
        }

        PlayfulPanel(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            backgroundColor = MaterialTheme.colorScheme.secondaryContainer,
            contentPadding = 20.dp
        ) {
            ProcessCard()
        }

        PlayfulPanel(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            backgroundColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentPadding = 20.dp
        ) {
            PortfolioContentCard()
        }
    }
}

@Composable
private fun HeroIntro(
    compact: Boolean,
    onProjectsClick: () -> Unit,
    onArticlesClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "✦  WELCOME TO MY SPACE",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Black,
            letterSpacing = 1.sp
        )

        Text(
            text = "Hey, I'm Zzw.\nI build with Kotlin.",
            style = if (compact) {
                MaterialTheme.typography.displaySmall
            } else {
                MaterialTheme.typography.displayLarge
            },
            fontWeight = FontWeight.Black,
            letterSpacing = (-1.5).sp,
            lineHeight = if (compact) 42.sp else 62.sp
        )

        Text(
            text = "I build applications and web experiences " +
                "with Kotlin, Compose Multiplatform, and Ktor.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TechnologyTag("Kotlin")
            TechnologyTag("Compose")
            TechnologyTag("Ktor")
        }

        Spacer(Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PlayfulActionButton(
                modifier = Modifier.weight(1f),
                text = "View my work ↗",
                backgroundColor = MaterialTheme.colorScheme.primary,
                onClick = onProjectsClick
            )

            PlayfulActionButton(
                modifier = Modifier.weight(1f),
                text = "Read articles ↗",
                backgroundColor = MaterialTheme.colorScheme.secondary,
                onClick = onArticlesClick
            )
        }
    }
}

@Composable
private fun HeroIdentity() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "✦",
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Black
        )

        Box(
            modifier = Modifier
                .size(150.dp)
                .background(
                    MaterialTheme.colorScheme.surface,
                    CircleShape
                )
                .border(
                    BorderStroke(
                        3.dp,
                        MaterialTheme.colorScheme.onSurface
                    ),
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Zzw",
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Black
            )
        }

        Spacer(Modifier.height(18.dp))

        Text(
            text = "KOTLIN DEVELOPER",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Black
        )

        Text(
            text = "KEEP BUILDING",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun CurrentProjectCard() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            CardEyebrow("CURRENTLY BUILDING")
            Text(
                text = "✦",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Black
            )
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "MyPortfolio",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Black
            )

            Text(
                text = "Kotlin · Compose · Ktor",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun ApproachCard() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        CardEyebrow("MY APPROACH")

        Text(
            text = "Learn.\nBuild. Refine.",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black,
            lineHeight = 34.sp
        )

        Text(
            text = "One idea at a time.",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun ProcessCard() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        CardEyebrow("THE PROCESS")

        Text(
            text = "Explore  →  Build  →  Understand",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
private fun PortfolioContentCard() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        CardEyebrow("WHAT YOU'LL FIND HERE")

        Text(
            text = "Projects, writing, and ideas from the process.",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
private fun CardEyebrow(
    text: String
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Black,
        letterSpacing = 0.8.sp
    )
}

@Composable
private fun TechnologyTag(
    text: String
) {
    val ink = MaterialTheme.colorScheme.onSurface
    val shape = RoundedCornerShape(10.dp)

    Surface(
        shape = shape,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, ink)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(
                horizontal = 10.dp,
                vertical = 7.dp
            ),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = ink
        )
    }
}

@Composable
private fun PlayfulActionButton(
    modifier: Modifier = Modifier,
    text: String,
    backgroundColor: Color,
    onClick: () -> Unit
) {
    val ink = MaterialTheme.colorScheme.onSurface
    val shape = RoundedCornerShape(15.dp)

    Box(
        modifier = modifier.padding(
            end = 5.dp,
            bottom = 5.dp
        )
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = 5.dp, y = 5.dp)
                .background(ink, shape)
        )

        Surface(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .border(
                    BorderStroke(2.dp, ink),
                    shape
                ),
            shape = shape,
            color = backgroundColor,
            contentColor = ink
        ) {
            Box(
                modifier = Modifier.padding(horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Black
                )
            }
        }
    }
}

@Composable
private fun PlayfulPanel(
    modifier: Modifier = Modifier,
    backgroundColor: Color,
    contentPadding: Dp = 24.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val ink = MaterialTheme.colorScheme.onSurface
    val shape = RoundedCornerShape(24.dp)

    Box(
        modifier = modifier.padding(
            end = 7.dp,
            bottom = 7.dp
        )
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = 7.dp, y = 7.dp)
                .background(ink, shape)
        )

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .border(
                    BorderStroke(2.dp, ink),
                    shape
                ),
            shape = shape,
            color = backgroundColor,
            contentColor = ink
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(contentPadding),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                content = content
            )
        }
    }
}
