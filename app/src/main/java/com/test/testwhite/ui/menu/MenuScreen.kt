package com.test.testwhite.ui.menu


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.test.testwhite.R
import com.test.testwhite.ui.components.CommonBackground
import com.test.testwhite.ui.components.MinimalDropdownMenu
import com.test.testwhite.ui.components.OutlineIconButton
import com.test.testwhite.ui.components.RoundIconButton

@Composable
fun MenuScreen(
    onPlay: () -> Unit,
    onSettings: () -> Unit,
    onResults: () -> Unit,
    onRules: () -> Unit
) {
    CommonBackground  {
        Box {
            Text(
                "Color Memory",
                color = Color.Yellow,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.TopCenter)
                    .padding(top = 40.dp)


            )

            MinimalDropdownMenu(
                modifier = Modifier.align(Alignment.TopEnd)
                    .padding(top = 20.dp),
                onHowClick = onRules,
                onSettingClick = onSettings
            )


            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

            Image(painter = painterResource(R.drawable.icon_2), contentDescription = "",
                modifier = Modifier
                    .size(300.dp))

                Spacer(Modifier.height(60.dp))

                RoundIconButton(icon = R.drawable.ic_play,  onClick = onPlay)

            }

            OutlineIconButton(
                modifier = Modifier.align(Alignment.BottomStart)
                    .padding(40.dp),
                icon = R.drawable.ic_trophy, onClick = onResults
            )
        }
    }
}

@Preview
@Composable
fun PreviewMenuUI() {
    MenuScreen(onPlay = {}, onSettings = {}, onResults = {}, onRules = {})
}