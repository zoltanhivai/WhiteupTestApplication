package com.test.testwhite.ui.rules

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
fun RulesUI(onBack: () -> Unit) {
    CommonBackground {
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("How to play", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(Modifier.height(12.dp))


                Column {
                    Text("1. Watch the sequence.", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)

                    Text(
                        "The game shows a sequence of flashing colored tiles. Each round adds one more tile to the sequence ",
                        color = TextOnDark,
                        fontSize = 16.sp
                    )
                }
                Spacer(Modifier.height(12.dp))

                Column {
                    Text("2. Remember the order.", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)

                    Text(
                        "Try to memorize the exact order in which the colors lit up.",
                        color = TextOnDark,
                        fontSize = 16.sp
                    )
                }
                Spacer(Modifier.height(12.dp))

                Column {
                    Text("3. Repeat the sequence.", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)

                    Text(
                        "Tap the tiles in the same order as shown.\n" +
                                "If you tap the wrong color — the game ends.",
                        color = TextOnDark,
                        fontSize = 16.sp
                    )
                }
                Spacer(Modifier.height(12.dp))

                Column {
                    Text("4. Each correct round increases your level.", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)

                    Text(
                        "The longer you survive, the faster and harder the game becomes.",
                        color = TextOnDark,
                        fontSize = 16.sp
                    )
                }
                Spacer(Modifier.height(12.dp))

                Column {
                    Text("5. Your score is the number of correct rounds.", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)

                    Text(
                        "Try to beat your best result!",
                        color = TextOnDark,
                        fontSize = 16.sp
                    )
                }
                Spacer(Modifier.height(12.dp))
            }
            CommonButton(text = "Back", onClick = onBack)
        }
    }
}

@Preview
@Composable
fun PreviewRulesUI() {
    RulesUI(onBack = {})
}