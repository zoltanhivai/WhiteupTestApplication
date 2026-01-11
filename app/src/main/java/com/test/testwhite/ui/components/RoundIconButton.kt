package com.test.testwhite.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.qqgamer.games.colormemory.ui.theme.BlueBase
import com.qqgamer.games.colormemory.ui.theme.BlueHi


@Composable
fun RoundIconButton(
    @DrawableRes icon: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (pressed) 0.96f else 1f, label = "")

    Surface(
        color = if (pressed) BlueHi else Color.White,
        shape = CircleShape,
        modifier = modifier

            .size(140.dp)
            .scale(scale)
            .shadow(
                elevation = 8.dp,
                shape = CircleShape
            )
            .clickable {
                pressed = true
                onClick()
                pressed = false
            }
    ) {

        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = if (pressed)  BlueHi else BlueBase,
            modifier = Modifier.size(32.dp)
        )

    }
}
