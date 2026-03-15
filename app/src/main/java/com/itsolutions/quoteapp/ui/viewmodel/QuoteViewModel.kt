package com.itsolutions.quoteapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.itsolutions.quoteapp.data.local.FavoritesManagerInterface
import com.itsolutions.quoteapp.data.repository.QuoteRepositoryInterface
import com.itsolutions.quoteapp.domain.model.Quote
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class QuoteViewModel(
    private val repository: QuoteRepositoryInterface,
    private val favoritesManager: FavoritesManagerInterface
) : ViewModel() {

    private val _quote = MutableStateFlow<Quote?>(null)
    val quote: StateFlow<Quote?> = _quote

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite

    fun loadRandomQuote() {
        var newQuote: Quote
        do {
            newQuote = repository.getRandomQuote()
        } while (newQuote.id == _quote.value?.id && repository.size() > 1)

        _quote.value = newQuote
        _isFavorite.value = favoritesManager.isFavorite(newQuote.id)
    }

    fun toggleFavorite() {
        val current = _quote.value ?: return
        if (_isFavorite.value) {
            favoritesManager.removeFavorite(current.id)
            _isFavorite.value = false
        } else {
            favoritesManager.addFavorite(current.id)
            _isFavorite.value = true
        }
    }
}