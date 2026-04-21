package com.example.currencyconvertorxml.modal

data class Currency(
    val documentation: String,
    val result: String,
    val supported_codes: List<List<String>>,
    val terms_of_use: String
)