package com.example.currencyconvertorxml.fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.currencyconvertorxml.R
import com.example.currencyconvertorxml.adapter.CurrencyAdapter
import com.example.currencyconvertorxml.databinding.CurrencyItemBinding
import com.example.currencyconvertorxml.databinding.FragmentCurrencyBinding
import com.example.currencyconvertorxml.modal.CurrencyUIState
import com.example.currencyconvertorxml.viewModel.CurrencyViewModel
import kotlinx.coroutines.launch

class CurrencyFragment : Fragment() {

    private  var _binding: FragmentCurrencyBinding?=null
    private val binding get()=_binding!!
    private lateinit var viewModel: CurrencyViewModel

private lateinit var adapter: CurrencyAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding= FragmentCurrencyBinding.inflate(inflater,container,false)
        return binding.root


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel= ViewModelProvider(this)[CurrencyViewModel::class.java]
        viewModel.getAllCurrency()

//        adapter= CurrencyAdapter(
//            emptyList(),
//        )
        val adapter= CurrencyAdapter(emptyList()){code ->

            val bundle= Bundle()

            bundle.putString("code",code)
            parentFragmentManager.setFragmentResult("apiKey", bundle)
            parentFragmentManager.popBackStack()



        }

        binding.currencyRecyclerView.layoutManager= LinearLayoutManager(requireContext())
        binding.currencyRecyclerView.adapter=adapter



        lifecycleScope.launch {
            viewModel.currency.collect {  state ->

                when(state){
                    is CurrencyUIState.Loading -> {

                    }
                    is CurrencyUIState.Success ->{
                        adapter.updatedList(state.data.supported_codes)

                    }
                    is CurrencyUIState.Error -> {

                    }
                }
            }
        }

    }


    }












