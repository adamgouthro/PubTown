

package com.example.pubtown.repository

import com.example.pubtown.data.dao.pubdao
import com.example.pubtown.data.dao.favouritedao
import com.example.pubtown.data.entity.pub
import kotlinx.coroutines.flow.Flow

class pubrepository(
    private val pubdao: pubdao,
    private val favouritedao: favouritedao
) {

    // Get all pubs
    val allPubs: Flow<List<pub>> = pubdao.getAllPubs()

    // Get favourite pubs
    val favouritePubs: Flow<List<pub>> = favouritedao.getFavourites()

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
}