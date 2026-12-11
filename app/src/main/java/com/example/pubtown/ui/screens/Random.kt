package com.example.pubtown.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.pubtown.MainViewModel
import androidx.compose.runtime.*
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.res.painterResource
import com.example.pubtown.R


@Composable
fun Random(viewModel: MainViewModel) {

    val pubs by viewModel.allPubs.collectAsState()

    // https://blog.zachklipp.com/remember-mutablestateof-a-cheat-sheet/
    // Holds one pub from allPubs -> holds the new value on slick
    var randomPub by remember { mutableStateOf<com.example.pubtown.data.entity.pub?>(null) }

    Column() {

        Row(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth()
                .height(350.dp),
            horizontalArrangement = Arrangement.Center

        ) {

            Column(
                modifier = Modifier.fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                randomPub?.let {
                    Text(it.name)
                    Text(it.address)
                    Text(it.hours)
                }
            }

        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {

            IconButton(
                onClick = { randomPub = pubs.random() },
                modifier = Modifier.size(150.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.r),
                    contentDescription = null,
                    tint = Color.Unspecified
                )
            }


//            Button(
//
//                onClick = {
//                    // DISPLAY A RANDOM PUB
//                    // Use .random to get a singular random pub from allPubs
//                    // Access that DB object with it.name, etc...
//                    randomPub = pubs.random()
//
//                },
//                colors = ButtonColors(
//                    containerColor = Color(0xFFB18A56),
//                    contentColor = Color.White,
//                    disabledContainerColor = Color(0xFFB18A56),
//                    disabledContentColor = Color.White
//                ),
//                modifier = Modifier.size(width = 150.dp, height = 100.dp)
//
//            )
//            {
//                Text("Randomize")
//            }
        }

    }
}
