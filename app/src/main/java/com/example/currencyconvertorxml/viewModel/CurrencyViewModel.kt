package com.example.currencyconvertorxml.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencyconvertorxml.modal.Constants
import com.example.currencyconvertorxml.modal.Convertor
import com.example.currencyconvertorxml.modal.Currency
import com.example.currencyconvertorxml.modal.CurrencyUIState
import com.example.currencyconvertorxml.repository.CurrencyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CurrencyViewModel: ViewModel() {

private val repo= CurrencyRepository()

    private val _currency= MutableStateFlow<CurrencyUIState<Currency>>(CurrencyUIState.Loading)
    val currency: StateFlow<CurrencyUIState<Currency>> =_currency


    private val _currencyConvertor= MutableStateFlow<CurrencyUIState<Convertor>>(CurrencyUIState.Loading)
    val currencyConvertor: StateFlow<CurrencyUIState<Convertor>> =_currencyConvertor


    fun getAllCurrency(){

        viewModelScope.launch {
            _currency.value= CurrencyUIState.Loading

            try{
               val result= repo.getAllCurrency(Constants.API_KEY)
                _currency.value= CurrencyUIState.Success(result)
            }
            catch(e:Exception){
                _currency.value= CurrencyUIState.Error(e.message?:"Error")
            }
        }
    }

    fun currencyConversion(from: String,to: String){
        viewModelScope.launch {

            _currencyConvertor.value= CurrencyUIState.Loading

            try{
                val convertorResult=repo.currencyConvertor(Constants.API_KEY,from,to)
               _currencyConvertor.value= CurrencyUIState.Success(convertorResult)

            }
            catch (e: Exception){
                _currencyConvertor.value= CurrencyUIState.Error(e.message?:"Error")

            }

        }
    }
}