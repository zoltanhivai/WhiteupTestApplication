package com.test.testwhite.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.testwhite.ui.components.CommonBackground
import com.test.testwhite.ui.components.CommonButton
import com.qqgamer.games.colormemory.ui.theme.TextOnDark

@Composable
fun SettingsUI(
    initialMusic: Boolean,
    initialVibration: Boolean,
    onMusicChange: (Boolean) -> Unit,
    onVibrationChange: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    var music by remember { mutableStateOf(initialMusic) }
    var vibration by remember { mutableStateOf(initialVibration) }

    CommonBackground {
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text("Settings", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Music", color = TextOnDark, fontSize = 18.sp)
                Switch(checked = music, onCheckedChange = {
                    music = it
                    onMusicChange(it)
                })
            }

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Vibration", color = TextOnDark, fontSize = 18.sp)
                Switch(checked = vibration, onCheckedChange = {
                    vibration = it
                    onVibrationChange(it)
                })
            }

            Spacer(Modifier.height(24.dp))
            CommonButton(text = "Back", onClick = onBack)
        }
    }
}

@Preview
@Composable
fun PreviewSettingsUI() {
    SettingsUI(true, true, {}, {}, {})
}