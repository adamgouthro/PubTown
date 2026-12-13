package com.example.pubtown.components

import android.Manifest
import android.R.attr.icon
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pubtown.MainViewModel
import com.example.pubtown.ui.screens.MapScreen
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pubtown.ui.screens.Favourites
import com.example.pubtown.ui.screens.Random
import com.example.pubtown.ui.screens.Settings
import androidx.compose.ui.Alignment


//Controls the look of all the nav buttons on the bottom bar.
@Composable
fun NavIcon(imageVector: ImageVector, description: String, selected: Boolean) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .background(
                color = if (selected) Color(0xFFC1CA87) else Color(0xFFA7B454),
                shape = MaterialTheme.shapes.small
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(imageVector = imageVector, contentDescription = description)
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Navigation() {
    // Navigation
    val navController = rememberNavController()
    var selectedIndex by remember { mutableIntStateOf(0) } // default set to 0

    // Initialize view model here and pass into screens
    val viewModel: MainViewModel = viewModel()
    // Begin: Ask permission to get device location.
    // Note: If permission is previously granted, the dialog won't appear and refreshLocation() will get called.
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        if (results.values.any { it }) {
            viewModel.refreshLocation() // call a function to get the current location for device
        }
    }

    LaunchedEffect(Unit) {
        launcher.launch(
            arrayOf(
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.ACCESS_FINE_LOCATION
            )
        )
    }
    // End: Ask permission to get device location.

    // Main display (top bar, screens, bottom nav bar)
    Scaffold(
        topBar = {
            //Allows the top text to be centered
            CenterAlignedTopAppBar(
                colors = topAppBarColors(
                    containerColor = Color(0xFF8C5832),
                    titleContentColor = Color(0xFF000000),
                ),
                title = {
                    Text("Pub Town",
                    fontWeight = FontWeight.Bold)
                }
            )
        },
        bottomBar = {
            //Color(0xFF######) allows you to change the color by changing ###### with the hex code of the color you want
            val itemColors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color(0xFFD85045),
                selectedTextColor = Color(0xFF000000),
                indicatorColor = Color.Transparent,
                unselectedIconColor = Color(0xFFD85045),
                unselectedTextColor = Color(0xFF000000),
            )

            NavigationBar(
                windowInsets = NavigationBarDefaults.windowInsets,
                containerColor = Color(0xFF8C5832))
            {
                NavigationBarItem(
                    icon = { NavIcon(Icons.Default.LocationOn, "MapScreen", selectedIndex == 0) },
                    label = { Text("MapScreen") },
                    selected = selectedIndex == 0,
                    onClick = {
                        selectedIndex = 0
                        navController.navigate(route = "MapScreen")
                    },
                    colors = itemColors
                    )
                NavigationBarItem(
                    icon = { NavIcon(Icons.Default.Favorite, "Favourites", selectedIndex == 1) },
                    label = { Text("Favourites") },
                    selected = selectedIndex == 1,
                    onClick = {
                        selectedIndex = 1
                        navController.navigate(route = "Favourites")
                    },
                    colors = itemColors
                    )
                NavigationBarItem(
                    icon = { NavIcon(Icons.Default.QuestionMark, "Random Pub", selectedIndex == 2) },
                    label = { Text("Random Pub") },
                    selected = selectedIndex == 2,
                    onClick = {
                        selectedIndex = 2
                        navController.navigate(route = "Random")
                    },
                    colors = itemColors
                    )
                NavigationBarItem(
                    icon = { NavIcon(Icons.Default.Settings, "Settings", selectedIndex == 2) },
                    label = { Text("Settings") },
                    selected = selectedIndex == 3,
                    onClick = {
                        selectedIndex = 3
                        navController.navigate(route = "Settings")
                    },
                    colors = itemColors
                )
            }
        }
    )
    { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "MapScreen",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = "MapScreen") {
                MapScreen(viewModel)
            }
            composable(route = "Favourites") {
                Favourites(viewModel)
            }
            composable(route = "Random") {
                Random(viewModel)
            }
            composable(route = "Settings") {
                Settings(viewModel)
            }
        }
    }
}