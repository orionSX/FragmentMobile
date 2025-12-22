package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment

class ProductDetailFragment : Fragment() {

    interface ProductDetailFragmentListener {
        fun onBackToProducts()
        fun onEditProduct(product: OfficeItem)
        fun onUpdateQuantity(productId: Int, newQuantity: Int)
        fun onDeleteProduct(productId: Int)
    }

    private var listener: ProductDetailFragmentListener? = null
    private lateinit var product: OfficeItem

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        product = arguments?.getSerializable("product") as OfficeItem


        val nameTextView = view.findViewById<TextView>(R.id.product_name)
        val descriptionTextView = view.findViewById<TextView>(R.id.product_description)
        val priceTextView = view.findViewById<TextView>(R.id.product_price)
        val quantityTextView = view.findViewById<TextView>(R.id.product_quantity)
        val categoryTextView = view.findViewById<TextView>(R.id.product_category)
        val totalValueTextView = view.findViewById<TextView>(R.id.total_value)
        val iconImageView = view.findViewById<ImageView>(R.id.product_icon)
        val categoryIndicator = view.findViewById<View>(R.id.category_indicator)
        val backButton = view.findViewById<Button>(R.id.back_button)
        val editButton = view.findViewById<Button>(R.id.edit_button)
        val deleteButton = view.findViewById<Button>(R.id.delete_button)
        val increaseButton = view.findViewById<Button>(R.id.increase_button)
        val decreaseButton = view.findViewById<Button>(R.id.decrease_button)


        nameTextView.text = product.name
        descriptionTextView.text = product.description
        priceTextView.text = "Цена: ${product.price} ₽"
        quantityTextView.text = "Остаток: ${product.quantity} шт."
        categoryTextView.text = "Категория: ${product.category.name}"
        totalValueTextView.text = "Общая стоимость: ${String.format("%.2f", product.price * product.quantity)} ₽"
        iconImageView.setImageResource(product.iconResId)


        categoryIndicator.setBackgroundColor(
            ContextCompat.getColor(requireContext(), product.category.colorResId)
        )


        backButton.setOnClickListener {
            listener?.onBackToProducts()
        }

        editButton.setOnClickListener {
            listener?.onEditProduct(product)
        }

        deleteButton.setOnClickListener {
            listener?.onDeleteProduct(product.id)
        }

        increaseButton.setOnClickListener {
            val newQuantity = product.quantity + 1
            listener?.onUpdateQuantity(product.id, newQuantity)
            quantityTextView.text = "Остаток: $newQuantity шт."
            totalValueTextView.text = "Общая стоимость: ${String.format("%.2f", product.price * newQuantity)} ₽"
        }

        decreaseButton.setOnClickListener {
            if (product.quantity > 0) {
                val newQuantity = product.quantity - 1
                listener?.onUpdateQuantity(product.id, newQuantity)
                quantityTextView.text = "Остаток: $newQuantity шт."
                totalValueTextView.text = "Общая стоимость: ${String.format("%.2f", product.price * newQuantity)} ₽"
            }
        }
    }

    fun setListener(listener: ProductDetailFragmentListener) {
        this.listener = listener
    }
}