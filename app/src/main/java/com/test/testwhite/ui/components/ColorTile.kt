package com.test.testwhite.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ColorTile(
    baseColor: Color,
    highlightColor: Color,
    isActive: Boolean,
    onVibrate: () -> Unit,
    onClick: () -> Unit,

) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    // Ефект натискання — вібро
    LaunchedEffect(isPressed) {
        if (isPressed) {
            onVibrate()
        }
    }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.94f else 1f,
        label = ""
    )

    val baseGradient = Brush.verticalGradient(
        listOf(
            baseColor.copy(alpha = 0.95f),
            baseColor.copy(alpha = 1f)
        )
    )

    val highlightGradient = Brush.verticalGradient(
        listOf(
            highlightColor.copy(alpha = 1f),
            highlightColor.copy(alpha = 0.85f)
        )
    )

    val pressedOverlay = Brush.verticalGradient(
        listOf(
            Color.Black.copy(alpha = 0.12f),
            Color.Transparent
        )
    )

    Box(
        modifier = Modifier
            .size(140.dp)
            .scale(scale)
            .shadow(
                elevation = if (isActive) 18.dp else 10.dp,
                shape = RoundedCornerShape(24.dp),
                clip = false
            )
            .background(
                brush = if (isActive) highlightGradient else baseGradient,
                shape = RoundedCornerShape(24.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
    ) {
        // Верхній світлий блиск
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.20f),
                            Color.Transparent
                        )
                    ),
                    shape = RoundedCornerShape(24.dp)
                )
        )

        // Press overlay
        if (isPressed) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = pressedOverlay,
                        shape = RoundedCornerShape(24.dp)
                    )
            )
        }
    }
}