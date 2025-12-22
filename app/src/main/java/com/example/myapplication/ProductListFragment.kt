package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductListFragment : Fragment() {

    interface ProductListFragmentListener {
        fun onProductSelected(product: OfficeItem)
        fun onProductLongClick(product: OfficeItem)
        fun onCategorySelected(category: Category?)
        fun onSortOptionSelected(sortOption: SortOption)
        fun onShowStatistics()
        fun onAddNewProduct()
    }

    private var listener: ProductListFragmentListener? = null
    private lateinit var productsAdapter: OfficeItemsAdapter
    private lateinit var categoriesAdapter: CategoriesAdapter
    private lateinit var totalValueText: TextView
    private var currentCategory: Category? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val productsRecyclerView = view.findViewById<RecyclerView>(R.id.products_recycler_view)
        productsRecyclerView.layoutManager = LinearLayoutManager(requireContext())


        val categoriesRecyclerView = view.findViewById<RecyclerView>(R.id.categories_recycler_view)
        categoriesRecyclerView.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        totalValueText = view.findViewById(R.id.total_value_text)


        val categories = createSampleCategories()
        val products = createSampleProducts(categories)


        categoriesAdapter = CategoriesAdapter(categories, { category ->
            currentCategory = category
            listener?.onCategorySelected(category)
            filterProductsByCategory(category, products)
        })
        categoriesRecyclerView.adapter = categoriesAdapter


        productsAdapter = OfficeItemsAdapter(products,
            onItemClick = { product ->
                listener?.onProductSelected(product)
            },
            onLongClick = { product ->
                listener?.onProductLongClick(product)
            }
        )
        productsRecyclerView.adapter = productsAdapter


        updateTotalValue(products)


        view.findViewById<Button>(R.id.sort_button).setOnClickListener {
            showSortDialog()
        }

        view.findViewById<Button>(R.id.stats_button).setOnClickListener {
            listener?.onShowStatistics()
        }

        view.findViewById<Button>(R.id.add_product_button).setOnClickListener {
            listener?.onAddNewProduct()
        }

        view.findViewById<Button>(R.id.show_all_button).setOnClickListener {
            currentCategory = null
            categoriesAdapter.setSelectedCategory(null)
            productsAdapter.updateData(products)
            updateTotalValue(products)
        }
    }

    private fun createSampleCategories(): List<Category> {
        return listOf(
            Category(1, "Ручки", android.R.color.holo_blue_light),
            Category(2, "Тетради", android.R.color.holo_green_light),
            Category(3, "Карандаши", android.R.color.holo_orange_light),
            Category(4, "Бумага", android.R.color.holo_red_light),
            Category(5, "Канцелярия", android.R.color.holo_purple)
        )
    }

    private fun createSampleProducts(categories: List<Category>): List<OfficeItem> {
        return listOf(
            OfficeItem(1, "Ручка гелевая синяя", "Гелевая ручка 0.7мм", 35.50, 24, categories[0]),
            OfficeItem(2, "Тетрадь 48 листов", "В клетку, спиральный переплет", 85.00, 12, categories[1]),
            OfficeItem(3, "Карандаш HB", "Деревянный карандаш средней твердости", 15.00, 50, categories[2]),
            OfficeItem(4, "Бумага А4", "Пачка 500 листов, 80г/м²", 450.00, 8, categories[3]),
            OfficeItem(5, "Степлер", "Степлер на 20 листов", 210.00, 5, categories[4]),
            OfficeItem(6, "Ручка шариковая черная", "Шариковая ручка 1.0мм", 25.00, 30, categories[0]),
            OfficeItem(7, "Тетрадь 96 листов", "В линейку, твердая обложка", 120.00, 7, categories[1]),
            OfficeItem(8, "Цветные карандаши", "Набор 12 цветов", 180.00, 15, categories[2]),
            OfficeItem(9, "Скрепки", "Коробка 100 шт", 45.00, 20, categories[4])
        )
    }

    private fun filterProductsByCategory(category: Category, allProducts: List<OfficeItem>) {
        val filtered = allProducts.filter { it.category.id == category.id }
        productsAdapter.updateData(filtered)
        updateTotalValue(filtered)
    }

    private fun updateTotalValue(products: List<OfficeItem>) {
        val total = products.sumOf { it.price * it.quantity }
        totalValueText.text = "Общая стоимость: ${String.format("%.2f", total)} ₽"
    }

    private fun showSortDialog() {
        // Здесь будет диалог для выбора сортировки
        // Временно просто сортируем по имени
        productsAdapter.sortItems(SortOption.BY_NAME)
    }

    fun setListener(listener: ProductListFragmentListener) {
        this.listener = listener
    }

    fun updateProductList(products: List<OfficeItem>) {
        productsAdapter.updateData(products)
        updateTotalValue(products)
    }
}