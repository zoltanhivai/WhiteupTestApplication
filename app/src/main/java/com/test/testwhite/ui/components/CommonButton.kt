package com.test.testwhite.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qqgamer.games.colormemory.ui.theme.BgGradientEnd
import com.qqgamer.games.colormemory.ui.theme.ButtonDarkBottom
import com.qqgamer.games.colormemory.ui.theme.ButtonDarkTop
import com.qqgamer.games.colormemory.ui.theme.ButtonLightBottom
import com.qqgamer.games.colormemory.ui.theme.ButtonLightTop
import com.qqgamer.games.colormemory.ui.theme.TextOnDark

@Composable
fun CommonButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        label = ""
    )

    val gradient = Brush.verticalGradient(
        colors = if (!isPressed)
            listOf(ButtonLightTop, ButtonLightBottom)
        else
            listOf(ButtonDarkTop, ButtonDarkBottom)
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .scale(scale)
            .shadow(
                elevation = if (isPressed) 4.dp else 8.dp,
                shape = RoundedCornerShape(18.dp),
                clip = false
            )
            .background(
                brush = gradient,
                shape = RoundedCornerShape(18.dp)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null, // без ripple, ми самі анімуємо
                onClick = onClick
            )
    ) {
        Text(
            text,
            color = if (isPressed) TextOnDark else BgGradientEnd,
            fontSize = 22.sp,
            fontWeight = FontWeight.Black
        )
    }
}