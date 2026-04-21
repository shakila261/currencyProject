package com.example.currencyconvertorxml.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.example.currencyconvertorxml.R
import com.example.currencyconvertorxml.databinding.FragmentHomeBinding
import com.example.currencyconvertorxml.viewModel.CurrencyViewModel


class HomeFragment : Fragment() {

private var _binding:FragmentHomeBinding?=null
    private val binding get()=_binding!!

    private lateinit var viewModel: CurrencyViewModel



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       _binding= FragmentHomeBinding.inflate(inflater,container,false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel= ViewModelProvider(this)[CurrencyViewModel::class.java]



        parentFragmentManager.setFragmentResultListener(
            "apiKey",
            viewLifecycleOwner
        ) { _, bundle ->

            val code = bundle.getString("code")
            binding.base.setText(code)
        }

        binding.convertor.setOnClickListener {
            val from=binding.base.text.toString()
            val to=binding.target.text.toString()
            viewModel.currencyConversion(from,to)



        }

        binding.base.setOnClickListener {
            // Fragment open
            parentFragmentManager.beginTransaction()
                .replace(
                    com.example.currencyconvertorxml.R.id.fragmentContainer,
                    CurrencyFragment()
                )
                .addToBackStack(null)
                .commit()
        }

        binding.target.setOnClickListener {
            // Fragment open
            parentFragmentManager.beginTransaction()
                .replace(
                    com.example.currencyconvertorxml.R.id.fragmentContainer,
                    CurrencyFragment()
                )
                .addToBackStack(null)
                .commit()
        }
    }


}