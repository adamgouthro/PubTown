

package com.example.pubtown


import android.annotation.SuppressLint
import android.app.Application
import android.location.Location
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.pubtown.data.pubtowndatabase
import com.example.pubtown.data.entity.pub
import com.example.pubtown.repository.pubrepository
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(app: Application) : AndroidViewModel(app) {

    private val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(app)

    // Database connection
    private val database = pubtowndatabase.getDatabase(app)

    private val repository = pubrepository(
        database.pubdao(),
        database.favouritedao(),
        database.visiteddao(),
        database.markersdao()
    )


    // Properties
    var location by mutableStateOf<Location?>(null)
        private set

    // Get all pubs
    val allPubs: StateFlow<List<pub>> = repository.allPubs.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    // Get favourite pubs
    val favouritePubs: StateFlow<List<pub>> = repository.favouritePubs.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    // Get visited pubs
    val visitedPubs: StateFlow<List<pub>> = repository.visitedPubs.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    // Functions

    // Refresh phone location
    @SuppressLint("MissingPermission")
    fun refreshLocation() {
        fusedLocationClient
            .getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { result ->
                location = result
                val latlng =
                    "latitude: ${location?.latitude}, longitude: ${location?.longitude}"
                Log.i("MainViewModel", "Phone is location at $latlng.")
            }
    }

    // Search pubs
    fun searchPubs(searchQuery: String) =
        repository.searchPubs(searchQuery)

    // Add a pub to favourites
    fun addFavourite(pubId: Int) {
        viewModelScope.launch {
            repository.addFavourite(pubId)
        }
    }

    // Remove a pub from favourites
    fun removeFavourite(pubId: Int) {
        viewModelScope.launch {
            repository.removeFavourite(pubId)
        }
    }

    // Check if a pub is favourited
    fun isFavourite(pubId: Int) =
        repository.isFavourite(pubId)

    // Mark a pub as visited
    fun addVisited(pubId: Int) {
        viewModelScope.launch {
            repository.addVisited(pubId)
        }
    }

    // Remove visited status from a pub
    fun removeVisited(pubId: Int) {
        viewModelScope.launch {
            repository.removeVisited(pubId)
        }
    }

    // Check if a pub is visited
    fun isVisited(pubId: Int) =
        repository.isVisited(pubId)

    val currentMarker: StateFlow<String> = repository.getMarker()
        .map { it?.marker ?: "beer" }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "beer")

    fun saveMarker(marker: String) {
        viewModelScope.launch {
            repository.saveMarker(marker)
        }
    }
}


