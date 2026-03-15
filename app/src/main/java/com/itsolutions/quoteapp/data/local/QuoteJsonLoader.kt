package com.itsolutions.quoteapp.data.local

import android.content.Context
import com.itsolutions.quoteapp.domain.model.Quote
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class QuoteJsonLoader(private val context: Context) {

    fun loadQuotes(): List<Quote> {

        val jsonString = context.assets
            .open("quotes.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<Quote>>() {}.type

        return Gson().fromJson(jsonString, type)
    }
}