package com.test.testwhite.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.test.testwhite.R

@Composable
fun MinimalDropdownMenu(
    modifier: Modifier = Modifier,
    onSettingClick:()-> Unit,
    onHowClick:()-> Unit
) {

    var expanded by remember { mutableStateOf(false) }
    Box(
        modifier = modifier
            .padding(16.dp)
    ) {
        IconButton(onClick = { expanded = !expanded }) {
            Icon(painter = painterResource(R.drawable.ic_more_vert), contentDescription = "More options", tint = Color.White)
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                leadingIcon = {
                    Icon(painter = painterResource(R.drawable.ic_settings), contentDescription = "More options", tint = Color.Black)
                },
                text = { Text("Settings", color = Color.Black) },
                onClick = onSettingClick
            )
            DropdownMenuItem(
                leadingIcon = {
                    Icon(painter = painterResource(R.drawable.ic_question_mark), contentDescription = "More options", tint = Color.Black)
                },
                text = { Text("How to play", color = Color.Black) },
                onClick = onHowClick
            )
        }
    }
}