package com.example.currencyconvertorxml.repository

import android.util.Log
import com.example.currencyconvertorxml.modal.Convertor
import com.example.currencyconvertorxml.modal.Currency
import com.example.currencyconvertorxml.network.RetrofitInstance

class CurrencyRepository {


suspend fun getAllCurrency(apiKey:String): Currency{
    return RetrofitInstance.api.getAllCurrency(apiKey)
}

    suspend fun currencyConvertor(apiKey: String,from:String,to:String): Convertor{
        return RetrofitInstance.api.currencyConvertor(apiKey,from,to)
    }

}