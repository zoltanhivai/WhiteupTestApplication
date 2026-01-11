package com.test.testwhite.ui.results

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
fun ResultsUI(bestScore: Int, onBack: () -> Unit) {
    CommonBackground {
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Your Best Score", fontSize = 28.sp, color = TextOnDark)
            Text(
                bestScore.toString(),
                fontSize = 64.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(Modifier.height(24.dp))
            CommonButton(text = "Back", onClick = onBack)
        }
    }
}

@Preview
@Composable
fun PreviewResultsUI() {
    ResultsUI(bestScore = 42, onBack = {})
}