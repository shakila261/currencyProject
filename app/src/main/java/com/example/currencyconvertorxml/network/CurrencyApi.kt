package com.example.currencyconvertorxml.network

import com.example.currencyconvertorxml.modal.Convertor
import com.example.currencyconvertorxml.modal.Currency
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CurrencyApi {

@GET("v6/{apiKey}/codes")
    suspend fun getAllCurrency(
        @Path("apiKey")apiKey: String
    ): Currency



    @GET("v6/{apiKey}/pair/{from}/{to}")
    suspend fun currencyConvertor(
        @Path("apiKey")apiKey:String,
        @Path("from")from:String,
        @Path("to")to:String
    ): Convertor


}