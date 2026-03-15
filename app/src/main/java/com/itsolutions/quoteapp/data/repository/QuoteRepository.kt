package com.itsolutions.quoteapp.data.repository

import android.content.Context
import com.itsolutions.quoteapp.data.local.QuoteJsonLoader
import com.itsolutions.quoteapp.domain.model.Quote

class QuoteRepository(context: Context) : QuoteRepositoryInterface {

    private val loader = QuoteJsonLoader(context)
    private val quotes: List<Quote> = loader.loadQuotes()

    override fun getRandomQuote(): Quote = quotes.random()

    override fun getAllQuotes(): List<Quote> = quotes

    override fun size(): Int = quotes.size
}


