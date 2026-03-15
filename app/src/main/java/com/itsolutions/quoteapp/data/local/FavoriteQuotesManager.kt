package com.itsolutions.quoteapp.data.local

import android.content.Context

class FavoriteQuotesManager(context: Context) : FavoritesManagerInterface {
    private val prefs = context.getSharedPreferences("favorites", Context.MODE_PRIVATE)
    private val favorites = prefs.getStringSet("favorites_set", emptySet())?.map { it.toInt() }?.toMutableSet() ?: mutableSetOf()

    override fun isFavorite(id: Int) = id in favorites

    override fun addFavorite(id: Int) {
        favorites.add(id)
        prefs.edit().putStringSet("favorites_set", favorites.map { it.toString() }.toSet()).apply()
    }

    override fun removeFavorite(id: Int) {
        favorites.remove(id)
        prefs.edit().putStringSet("favorites_set", favorites.map { it.toString() }.toSet()).apply()
    }
}