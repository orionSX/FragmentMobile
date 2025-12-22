package com.example.myapplication

import kotlinx.serialization.Serializable

@Serializable
data class OfficeItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val quantity: Int,
    val category: Category,
    val iconResId: Int = when ((1..4).random()) {
        1 -> android.R.drawable.ic_menu_edit
        2 -> android.R.drawable.ic_menu_save
        3 -> android.R.drawable.ic_menu_add
        else -> android.R.drawable.ic_menu_delete
    }
) : java.io.Serializable

data class Category(
    val id: Int,
    val name: String,
    val colorResId: Int
)

enum class SortOption {
    BY_NAME, BY_PRICE_ASC, BY_PRICE_DESC, BY_QUANTITY
}