package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class CategoriesAdapter(
    private var categories: List<Category>,
    private val onCategoryClick: (Category) -> Unit,
    private var selectedCategoryId: Int? = null
) : RecyclerView.Adapter<CategoriesAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.category_name)
        val count: TextView = itemView.findViewById(R.id.category_count)
        val container: View = itemView.findViewById(R.id.category_container)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val category = categories[position]

        holder.name.text = category.name
        holder.count.text = "15" // В реальном приложении нужно считать товары в категории

        // Устанавливаем цвет категории
        holder.container.setBackgroundColor(
            ContextCompat.getColor(holder.itemView.context, category.colorResId)
        )

        // Подсвечиваем выбранную категорию
        if (category.id == selectedCategoryId) {
            holder.container.alpha = 0.8f
        } else {
            holder.container.alpha = 0.4f
        }

        holder.itemView.setOnClickListener {
            selectedCategoryId = category.id
            notifyDataSetChanged()
            onCategoryClick(category)
        }
    }

    override fun getItemCount(): Int = categories.size

    fun updateData(newCategories: List<Category>) {
        categories = newCategories.toMutableList()
        notifyDataSetChanged()
    }

    fun setSelectedCategory(categoryId: Int?) {
        selectedCategoryId = categoryId
        notifyDataSetChanged()
    }
}