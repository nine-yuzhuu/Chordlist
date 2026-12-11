package com.metrolist.shared.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass
import dev.chrisbanes.haze.hazeSource

internal val LocalGlassHaze = compositionLocalOf<HazeState?> { null }

@Composable
internal fun glassSourceModifier(): Modifier {
    val state = LocalGlassHaze.current ?: return Modifier
    return Modifier.hazeSource(state)
}

@Composable
internal fun glassSurfaceModifier(glassShape: RoundedCornerShape, glassTint: Color): Modifier {
    val state = LocalGlassHaze.current ?: return Modifier
    val style = remember(glassShape, glassTint) {
        GlassStyle.regular.then {
            tint(glassTint)
            shape(glassShape)
        }
    }
    return Modifier.hazeGlass(input = HazeInput.Backdrop(state), style = style)
}
