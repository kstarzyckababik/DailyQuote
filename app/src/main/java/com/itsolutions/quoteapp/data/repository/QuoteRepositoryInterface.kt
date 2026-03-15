package com.itsolutions.quoteapp.data.repository

import com.itsolutions.quoteapp.domain.model.Quote

interface QuoteRepositoryInterface {
    fun getAllQuotes(): List<Quote>
    fun getRandomQuote(): Quote
    fun size(): Int
}

