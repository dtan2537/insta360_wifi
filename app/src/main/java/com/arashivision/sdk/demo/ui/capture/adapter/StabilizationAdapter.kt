package com.arashivision.sdk.demo.ui.capture.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.arashivision.sdk.demo.R
import com.arashivision.sdk.demo.ui.capture.StabilizationOption

class StabilizationAdapter(
    private val options: List<StabilizationOption>,
    private val onItemClick: (StabilizationOption) -> Unit
) : RecyclerView.Adapter<StabilizationAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvOptionName: TextView = view.findViewById(R.id.tv_option_name)
        val tvOptionDescription: TextView = view.findViewById(R.id.tv_option_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_stabilization_option, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val option = options[position]
        holder.tvOptionName.text = option.name
        holder.tvOptionDescription.text = option.description
        holder.itemView.setOnClickListener { onItemClick(option) }
    }

    override fun getItemCount() = options.size
}