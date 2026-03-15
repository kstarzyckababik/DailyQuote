package com.itsolutions.quoteapp

import com.itsolutions.quoteapp.data.local.FavoritesManagerInterface

class FakeFavoritesManager : FavoritesManagerInterface {
    private val favorites = mutableSetOf<Int>()

    override fun isFavorite(id: Int) = id in favorites
    override fun addFavorite(id: Int) { favorites.add(id) }
    override fun removeFavorite(id: Int) { favorites.remove(id) }
}