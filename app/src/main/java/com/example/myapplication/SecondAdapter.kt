package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class SecondItem(
    val id: Int,
    val name: String,
    val description: String,
    val value: Double
)

class SecondAdapter(
    private val items: List<SecondItem>,
    private val onItemClick: (SecondItem) -> Unit
) : RecyclerView.Adapter<SecondAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.title)
        val description: TextView = itemView.findViewById(R.id.subtitle)
        val value: TextView = itemView.findViewById(R.id.extra_info)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.custom_list_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.name.text = item.name
        holder.description.text = item.description
        holder.value.text = "Value: ${item.value}"


        holder.itemView.findViewById<ImageView>(R.id.icon).visibility = View.GONE

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = items.size
    fun updateData(newItems: List<SecondItem>) {
        (items as? MutableList)?.clear()
        (items as? MutableList)?.addAll(newItems)
        notifyDataSetChanged()
    }
}