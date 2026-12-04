package com.example.pubtown.ui.screens

import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.pubtown.MainViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.mapbox.maps.extension.style.expressions.dsl.generated.mod

@Composable
fun Favourites(viewModel: MainViewModel) {

    // Favourited/Starred Markers will show up here
    // If IsFavourite is True, entered here
    // RememberState of favourites locally
    Box() {

        val favouritePubs by viewModel.favouritePubs.collectAsState()

        Column() {

            Row(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = "Favourites",
                    fontSize = 35.sp,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Italic
                )
            }

            HorizontalDivider(thickness = 1.dp, color = Color.Black)
        }

        LazyColumn(

        ) {

            items(items = favouritePubs) { pub ->

                Row() {

                    // Favourite Bar Functionality
                    Column(Modifier.weight(1.5f)) {
                        Text(text = pub.name)
                        Text(text = pub.address)
                    }

                    // Remove a favourite on button click
                    Button(

                        onClick = {
                            viewModel.removeFavourite(pub.id)
                        },
                        colors = ButtonColors(
                            containerColor = Color(0xFFB18A56), contentColor = Color.White, disabledContainerColor = Color(0xFFB18A56), disabledContentColor = Color.White
                        )

                    )
                    {
                        Text("Remove")
                    }

                    // GO TO/SELECT BUTTON HERE

                }

                HorizontalDivider(thickness = 1.dp, color = Color.Black)

            }

        }
    }

}