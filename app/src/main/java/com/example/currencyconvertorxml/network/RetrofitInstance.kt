package com.example.currencyconvertorxml.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {



   val api: CurrencyApi= Retrofit
       .Builder()
       .baseUrl("https://v6.exchangerate-api.com/")
       .addConverterFactory(GsonConverterFactory.create())
       .build()
       .create(CurrencyApi::class.java)


}