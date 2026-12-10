package com.metrolist.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

internal val GlossyRimBorder =
    BorderStroke(
        1.dp,
        Brush.linearGradient(listOf(Color.White.copy(alpha = 0.55f), Color.White.copy(alpha = 0.06f))),
    )

internal val GlossySheen =
    Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.20f), Color.Transparent))
