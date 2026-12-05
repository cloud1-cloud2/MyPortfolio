
package com.example.myportfolio.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

internal val AppShapes = Shapes(
    // Small components: buttons, chips and compact elements.
    small = RoundedCornerShape(8.dp),

    // Medium components: cards, text fields and standard containers.
    medium = RoundedCornerShape(16.dp),

    // Large components: prominent cards and large surfaces.
    large = RoundedCornerShape(24.dp)
)
