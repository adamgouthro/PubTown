

package com.example.pubtown.repository

import com.example.pubtown.data.dao.pubdao
import com.example.pubtown.data.dao.favouritedao
import com.example.pubtown.data.dao.markersdao
import com.example.pubtown.data.dao.visiteddao
import com.example.pubtown.data.entity.Markers
import com.example.pubtown.data.entity.pub
import kotlinx.coroutines.flow.Flow

class pubrepository(
    private val pubdao: pubdao,
    private val favouritedao: favouritedao,
    private val visiteddao: visiteddao,
    private val markersdao: markersdao
) {

    // Get all pubs
    val allPubs: Flow<List<pub>> = pubdao.getAllPubs()

    // Get favourite pubs
    val favouritePubs: Flow<List<pub>> = favouritedao.getFavourites()

    // Get visited pubs
    val visitedPubs: Flow<List<pub>> = visiteddao.getVisited()

    // Search pubs
    fun searchPubs(searchQuery: String): Flow<List<pub>> {
        return pubdao.searchPubs(searchQuery)
    }

    // Add a favourite
    suspend fun addFavourite(pubId: Int) {
        favouritedao.addFavourite(pubId)
    }

    // Remove a favourite
    suspend fun removeFavourite(pubId: Int) {
        favouritedao.removeFavourite(pubId)
    }

    // Check if a pub is favourited
    fun isFavourite(pubId: Int): Flow<Boolean> {
        return favouritedao.isFavourite(pubId)
    }

    // Mark a pub as visited
    suspend fun addVisited(pubId: Int) {
        visiteddao.addVisited(pubId)
    }

    // Remove visited status from a pub
    suspend fun removeVisited(pubId: Int) {
        visiteddao.removeVisited(pubId)
    }

    // Check if a pub is visited
    fun isVisited(pubId: Int): Flow<Boolean> {
        return visiteddao.isVisited(pubId)
    }

    // Get marker from Markers
    fun getMarker() : Flow<Markers?> = markersdao.getMarkers()


    // save marker (string) unders markers entity
    suspend fun saveMarker(marker: String) {
        markersdao.saveMarker(Markers(marker = marker))
    }

}
