package com.example.pubtown.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pubtown.MainViewModel
import com.example.pubtown.R

@Composable
fun Settings(viewModel: MainViewModel) {

    Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {

        Text(
            text = "Settings",
            fontSize = 35.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic
        )

        HorizontalDivider(thickness = 1.dp, color = Color.Black)

        Text(
            text = "Custom Markers",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(top = 5.dp)
        )

        Row (modifier = Modifier.fillMaxWidth().padding(10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly) {

            IconButton(
                onClick = {
                    viewModel.saveMarker("beer")
                },
                modifier = Modifier.size(60.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.beer),
                    contentDescription = null,
                    tint = Color.Unspecified,
                )
            }

            IconButton(
                onClick = {
                    viewModel.saveMarker("blue")
                },
                modifier = Modifier.size(60.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.blue),
                    contentDescription = null,
                    tint = Color.Unspecified
                )
            }

            IconButton(
                onClick = {
                    viewModel.saveMarker("red")
                },
                modifier = Modifier.size(60.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.red),
                    contentDescription = null,
                    tint = Color.Unspecified
                )
            }

        }

    }


}