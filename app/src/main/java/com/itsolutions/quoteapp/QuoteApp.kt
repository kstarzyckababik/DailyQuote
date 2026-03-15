package com.itsolutions.quoteapp

import com.itsolutions.quoteapp.ui.screen.QuoteScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.itsolutions.quoteapp.data.local.FavoriteQuotesManager
import com.itsolutions.quoteapp.data.repository.QuoteRepository
import com.itsolutions.quoteapp.ui.viewmodel.QuoteViewModel


@Composable

fun QuoteApp() {
    val context = LocalContext.current
    val repository = remember { QuoteRepository(context) }
    val favoritesManager = remember { FavoriteQuotesManager(context) }
    val viewModel = remember { QuoteViewModel(repository, favoritesManager) }

    val quote by viewModel.quote.collectAsState()
    val isFavorite by viewModel.isFavorite.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadRandomQuote()
    }

    QuoteScreen(
        quote = quote,
        isFavorite = isFavorite,
        onNewQuote = { viewModel.loadRandomQuote() },
        onToggleFavorite = { viewModel.toggleFavorite() }
    )
}

