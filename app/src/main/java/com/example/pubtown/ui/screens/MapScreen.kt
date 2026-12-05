package com.example.pubtown.ui.screens

import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import com.example.pubtown.MainViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme

//please commit


import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.MapboxMap

import com.mapbox.maps.MapboxExperimental
import com.mapbox.maps.extension.compose.annotation.Marker

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pubtown.R
import com.example.pubtown.data.entity.pub

import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.annotation.generated.PointAnnotation
import com.mapbox.maps.extension.compose.annotation.rememberIconImage


@OptIn(MapboxExperimental::class)
@Composable
fun MapScreen(viewModel: MainViewModel) {

    val location = viewModel.location

    // https://developer.android.com/reference/kotlin/androidx/compose/runtime/collectAsState.composable
    // collect pub data from room
    val pubs by viewModel.allPubs.collectAsState()

    // https://docs.mapbox.com/help/tutorials/android-interactions/?step=4
    // store currently selected pub
    var selectedPub by remember { mutableStateOf<pub?>(null) }

    if (location != null) {

        val latitude = location.latitude
        val longitude = location.longitude

        val point = Point.fromLngLat(longitude, latitude)

        val viewportState = rememberMapViewportState {
            setCameraOptions {
                center(point)
                zoom(11.0)
            }
        }

        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            MapboxMap(
                modifier = Modifier.fillMaxSize(),
                mapViewportState = viewportState
            ) {
//            Marker(
//                point = point,
//                color = Color.Red,
//                //stroke changes the outline of the marker
//                stroke = Color.Black
//            )

                // Source : https://docs.mapbox.com/android/maps/guides/add-your-data/annotations/
                val marker = rememberIconImage(
                    key = "beer-marker",
                    painter = painterResource(id = R.drawable.beer)
                )

                // REMOVED DEFAULT MARKER IN CENTER OF HALIFAX
//                PointAnnotation(point = point) {
//                    iconImage = marker
//                    iconSize = 0.35
//                }

                pubs.forEach { pub ->
                    val pubPoint = Point.fromLngLat(
                        pub.longitude,
                        pub.latitude
                    )

                    PointAnnotation(
                        point = pubPoint,
                        onClick = {
                            selectedPub = pub
                            true
                        }
                    ) {
                        iconImage = marker
                        iconSize = 0.35
                    }
                }
            }
            selectedPub?.let { pub ->

                PubInfoCard(
                    pub = pub,
                    onClose = {
                        selectedPub = null
                    },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .fillMaxHeight(0.35f),
                    viewModel = viewModel
                )
            }
        }

    }
}

// display card for selected pub
@Composable
fun PubInfoCard(pub: pub,onClose: () -> Unit, modifier: Modifier = Modifier, viewModel: MainViewModel) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(
            topStart = 10.dp,
            topEnd = 10.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
            contentColor = Color.Black
        )
    ){
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ){

            Text(
                text = pub.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Address:\n${pub.address}",
                fontSize = 18.sp,
                fontStyle = FontStyle.Italic
            )

            Text(
                text = "Hours:\n${pub.hours}",
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Description:\n${pub.description}",
                fontStyle = FontStyle.Italic
            )


            Row(modifier = Modifier.fillMaxWidth()) {

                Button(
                    onClick = onClose,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB18A56)
                    ),
                    modifier = Modifier.padding(end = 5.dp)
                ) {
                    Text("Close")
                }

                // Favourite or Un-Favourite Pubs Button
                if (pub.isfavourite == false) {

                    Button(

                        onClick = { viewModel.addFavourite(pub.id) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFB18A56)
                        )
                    ) {
                        Text("Favourite")
                    }

                } else if (pub.isfavourite == true) {

                    Button(

                        onClick = { viewModel.removeFavourite(pub.id) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFB18A56)
                        )
                    ) {
                        Text("Un-Favourite")
                    }

                }

            }
        }
    }
}









