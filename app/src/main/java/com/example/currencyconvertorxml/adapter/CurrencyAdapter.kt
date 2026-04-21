package com.example.currencyconvertorxml.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.currencyconvertorxml.databinding.CurrencyItemBinding
import com.example.currencyconvertorxml.modal.Currency


class CurrencyAdapter(
    var currencyList: List<List<String>>,
    var listner:(String)->Unit,

    


): RecyclerView.Adapter<CurrencyAdapter.CurrencyHolder>(){

    fun updatedList(newItem:List<List<String>>){

        currencyList=newItem
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CurrencyHolder {
       val view= CurrencyItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return CurrencyHolder(view)
    }

    override fun onBindViewHolder(
        holder: CurrencyHolder,
        position: Int
    ) {

     val item=currencyList[position]
        holder.binding.code.text=item[0]
        holder.binding.rupees.text=item[1]

holder.binding.root.setOnClickListener {
   listner(item[0])
    listner(item[1])

}
    }

    override fun getItemCount(): Int {
      return currencyList.size
    }


    class CurrencyHolder(val binding: CurrencyItemBinding): RecyclerView.ViewHolder(binding.root)
}