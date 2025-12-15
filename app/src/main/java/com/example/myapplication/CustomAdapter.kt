package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class CustomItem(
    val title: String,
    val subtitle: String,
    val extraInfo: String,
    val iconResId: Int
)

class CustomAdapter(
    private val items: List<CustomItem>,
    private val onItemClick: (CustomItem) -> Unit
) : RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.title)
        val subtitle: TextView = itemView.findViewById(R.id.subtitle)
        val extraInfo: TextView = itemView.findViewById(R.id.extra_info)
        val icon: ImageView = itemView.findViewById(R.id.icon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.custom_list_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.title.text = item.title
        holder.subtitle.text = item.subtitle
        holder.extraInfo.text = item.extraInfo
        holder.icon.setImageResource(item.iconResId)

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = items.size
    fun updateData(newItems: List<CustomItem>) {
        (items as? MutableList)?.clear()
        (items as? MutableList)?.addAll(newItems)
        notifyDataSetChanged()
    }
}