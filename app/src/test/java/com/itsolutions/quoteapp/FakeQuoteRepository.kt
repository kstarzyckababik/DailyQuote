package com.itsolutions.quoteapp

import com.itsolutions.quoteapp.data.repository.QuoteRepositoryInterface
import com.itsolutions.quoteapp.domain.model.Quote

class FakeQuoteRepository : QuoteRepositoryInterface {
    private val quotes = listOf(
        Quote(1, "First quote", "Author A"),
        Quote(2, "Second quote", "Author B")
    )

    override fun getAllQuotes() = quotes
    override fun getRandomQuote() = quotes.random()
    override fun size() = quotes.size
}