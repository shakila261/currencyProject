package com.example.currencyconvertorxml.modal
 sealed class CurrencyUIState<out T> {

    object Loading: CurrencyUIState<Nothing>()
     data class Success<T>(val data :T): CurrencyUIState<T>()
     data class Error<Nothing>(val message:String): CurrencyUIState<Nothing>()

}