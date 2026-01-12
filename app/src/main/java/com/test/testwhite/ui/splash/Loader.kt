package com.test.testwhite.ui.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ShapeDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.test.testwhite.R

@Composable
fun Loader() {

    Box (modifier = Modifier.fillMaxSize()
    ){
        Image(
            painter = painterResource(R.drawable.icon_2),
            contentDescription = null,
            modifier = Modifier.size(200.dp)
                .clip(shape = ShapeDefaults.ExtraLarge)
                .align(Alignment.Center)
        )

        CircularProgressIndicator(
            modifier = Modifier
                .padding(bottom = 60.dp)
                .size(100.dp)
                .align(Alignment.BottomCenter)
               ,
            color = Color(0xFF8E2DE2),
            strokeWidth = 8.dp
        )
    }

}