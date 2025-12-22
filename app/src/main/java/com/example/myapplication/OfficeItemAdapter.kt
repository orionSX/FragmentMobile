package com.example.myapplication


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class OfficeItemsAdapter(
    private var items: List<OfficeItem>,
    private val onItemClick: (OfficeItem) -> Unit,
    private val onLongClick: (OfficeItem) -> Unit
) : RecyclerView.Adapter<OfficeItemsAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.title)
        val description: TextView = itemView.findViewById(R.id.subtitle)
        val price: TextView = itemView.findViewById(R.id.extra_info)
        val quantity: TextView = itemView.findViewById(R.id.quantity_text)
        val category: TextView = itemView.findViewById(R.id.category_text)
        val icon: ImageView = itemView.findViewById(R.id.icon)
        val categoryIndicator: View = itemView.findViewById(R.id.category_indicator)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_office_product, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.name.text = item.name
        holder.description.text = item.description
        holder.price.text = "Цена: ${item.price} ₽"
        holder.quantity.text = "Остаток: ${item.quantity} шт."
        holder.category.text = item.category.name
        holder.icon.setImageResource(item.iconResId)


        holder.categoryIndicator.setBackgroundColor(
            ContextCompat.getColor(holder.itemView.context, item.category.colorResId)
        )

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }

        holder.itemView.setOnLongClickListener {
            onLongClick(item)
            true
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<OfficeItem>) {
        items = newItems.toMutableList()
        notifyDataSetChanged()
    }

    fun sortItems(sortOption: SortOption) {
        val sorted = when (sortOption) {
            SortOption.BY_NAME -> items.sortedBy { it.name }
            SortOption.BY_PRICE_ASC -> items.sortedBy { it.price }
            SortOption.BY_PRICE_DESC -> items.sortedByDescending { it.price }
            SortOption.BY_QUANTITY -> items.sortedByDescending { it.quantity }
        }
        updateData(sorted)
    }
}