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

//please commit


import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.MapboxMap

import com.mapbox.maps.MapboxExperimental
import com.mapbox.maps.extension.compose.annotation.Marker

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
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

                PointAnnotation(point = point) {
                    iconImage = marker
                    iconSize = 0.35
                }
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
                        .fillMaxHeight(0.35f)
                )
            }
        }

    }
}

// display card for selected pub
@Composable
fun PubInfoCard(pub: pub,onClose: () -> Unit, modifier: Modifier = Modifier){

    Card(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(pub.name)

            Text(pub.address)

            Text(pub.hours)

            Text(pub.description)
        }
    }
}









