package com.test.testwhite.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.testwhite.ui.components.ColorTile
import com.test.testwhite.ui.components.CommonBackground
import com.test.testwhite.ui.components.CommonButton
import com.qqgamer.games.colormemory.ui.theme.AccentYellow
import com.qqgamer.games.colormemory.ui.theme.BlueBase
import com.qqgamer.games.colormemory.ui.theme.BlueHi
import com.qqgamer.games.colormemory.ui.theme.GreenBase
import com.qqgamer.games.colormemory.ui.theme.GreenHi
import com.qqgamer.games.colormemory.ui.theme.RedBase
import com.qqgamer.games.colormemory.ui.theme.RedHi
import com.qqgamer.games.colormemory.ui.theme.TextOnDark
import com.qqgamer.games.colormemory.ui.theme.YellowBase
import com.qqgamer.games.colormemory.ui.theme.YellowHi

@Composable
fun GameUI(
    colorsActive: List<Boolean>,
    isShowing: Boolean,
    isGameOver: Boolean,
    vibration: Boolean,
    level: Int,
    onStart: () -> Unit,
    onPress: (Int) -> Unit
) {

    CommonBackground {
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Header(isShowing = isShowing, isGameOver = isGameOver, level = level)

            TilesGrid(
                active = colorsActive,
                onPress = onPress
            )

            CommonButton(text = if (isGameOver) "Restart" else "Start", onClick = onStart)
        }
    }
}

@Composable
private fun Header(isShowing: Boolean, isGameOver: Boolean, level: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Level $level", color = TextOnDark, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        when {
            isGameOver -> Text("Game Over", color = AccentYellow, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            isShowing  -> Text("Watch the sequence", color = TextOnDark)
            else       -> Text("Your turn", color = TextOnDark)
        }
    }
}

@Composable
private fun TilesGrid(
    active: List<Boolean>,
    onPress: (Int) -> Unit
) {
    // Порядок: 0=Red, 1=Green, 2=Blue, 3=Yellow
    val base  = listOf(RedBase, GreenBase, BlueBase, YellowBase)
    val hi    = listOf(RedHi,   GreenHi,   BlueHi,   YellowHi)

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ColorTile(baseColor = base[0], highlightColor = hi[0], isActive = active[0], onVibrate = {}) { onPress(0) }
            ColorTile(baseColor = base[1], highlightColor = hi[1], isActive = active[1], onVibrate = {}) { onPress(1) }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            ColorTile(baseColor = base[2], highlightColor = hi[2], isActive = active[2], onVibrate = {})  { onPress(2) }
            ColorTile(baseColor = base[3], highlightColor = hi[3], isActive = active[3], onVibrate = {}) { onPress(3) }
        }
    }
}

@Preview
@Composable
private fun PreviewGameUI() {
    GameUI(
        colorsActive = listOf(false, false, false, false),
        isShowing = false,
        isGameOver = false,
        level = 1,
        vibration = false,
        onStart = {},
        onPress = {}
    )
}