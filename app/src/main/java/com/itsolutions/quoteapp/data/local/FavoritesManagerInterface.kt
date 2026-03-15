package com.itsolutions.quoteapp.data.local

interface FavoritesManagerInterface {
    fun isFavorite(id: Int): Boolean
    fun addFavorite(id: Int)
    fun removeFavorite(id: Int)
}