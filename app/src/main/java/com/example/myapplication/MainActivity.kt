package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


import androidx.appcompat.app.AlertDialog


class MainActivity : AppCompatActivity(),
    ProductListFragment.ProductListFragmentListener,
    ProductDetailFragment.ProductDetailFragmentListener {

    private lateinit var currentProductList: MutableList<OfficeItem>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        setContentView(R.layout.activity_main)
        setupStatusBar()

        currentProductList = createInitialProducts().toMutableList()
        val tabletModeButton = findViewById<Button>(R.id.tablet_mode_button)
        tabletModeButton?.setOnClickListener {
            openTabletMode()
        }
        if (savedInstanceState == null) {
            showProductListFragment()
        }
    }
    private fun openTabletMode() {
        AlertDialog.Builder(this)
            .setTitle("Переключение режима")
            .setMessage("Перейти в планшетный режим? (Двухпанельный интерфейс)")
            .setPositiveButton("Перейти") { _, _ ->
                val intent = Intent(this, TabletActivity::class.java)




                startActivity(intent)
                Toast.makeText(this, "Режим планшета активирован", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
    private fun setupStatusBar() {

        window.statusBarColor = getColor(android.R.color.white)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
    }

    private fun createInitialProducts(): List<OfficeItem> {
        val categories = listOf(
            Category(1, "Ручки", android.R.color.holo_blue_light),
            Category(2, "Тетради", android.R.color.holo_green_light),
            Category(3, "Карандаши", android.R.color.holo_orange_light),
            Category(4, "Бумага", android.R.color.holo_red_light),
            Category(5, "Канцелярия", android.R.color.holo_purple)
        )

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

    private fun showProductListFragment() {
        val fragment = ProductListFragment().apply {
            setListener(this@MainActivity)
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    private fun showProductDetailFragment(product: OfficeItem) {
        val fragment = ProductDetailFragment().apply {
            arguments = Bundle().apply {
                putSerializable("product", product)
            }
            setListener(this@MainActivity)
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }


    override fun onProductSelected(product: OfficeItem) {
        showProductDetailFragment(product)
    }

    override fun onProductLongClick(product: OfficeItem) {
        AlertDialog.Builder(this)
            .setTitle("Быстрое действие")
            .setMessage("${product.name}\nУвеличить количество на 10?")
            .setPositiveButton("Да") { _, _ ->
                val newQuantity = product.quantity + 10
                onUpdateQuantity(product.id, newQuantity)
                Toast.makeText(this, "Количество обновлено", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Нет", null)
            .show()
    }

    override fun onCategorySelected(category: Category?) {
        Toast.makeText(this, "Выбрана категория: ${category?.name ?: "Все"}", Toast.LENGTH_SHORT).show()
    }

    override fun onSortOptionSelected(sortOption: SortOption) {
        Toast.makeText(this, "Сортировка: $sortOption", Toast.LENGTH_SHORT).show()
    }

    override fun onShowStatistics() {
        val totalValue = currentProductList.sumOf { it.price * it.quantity }
        val avgPrice = currentProductList.map { it.price }.average()
        val totalItems = currentProductList.sumOf { it.quantity }

        AlertDialog.Builder(this)
            .setTitle("Статистика склада")
            .setMessage(
                "Общая стоимость: ${String.format("%.2f", totalValue)} ₽\n" +
                        "Средняя цена: ${String.format("%.2f", avgPrice)} ₽\n" +
                        "Всего товаров: $totalItems шт.\n" +
                        "Количество позиций: ${currentProductList.size}"
            )
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onAddNewProduct() {
        AlertDialog.Builder(this)
            .setTitle("Новый товар")
            .setMessage("Функция добавления нового товара будет реализована в следующей версии")
            .setPositiveButton("OK", null)
            .show()
    }


    override fun onBackToProducts() {
        supportFragmentManager.popBackStack()
    }

    override fun onEditProduct(product: OfficeItem) {
        AlertDialog.Builder(this)
            .setTitle("Редактирование")
            .setMessage("Редактирование товара '${product.name}' будет реализовано в следующей версии")
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onUpdateQuantity(productId: Int, newQuantity: Int) {
        val productIndex = currentProductList.indexOfFirst { it.id == productId }
        if (productIndex != -1) {
            currentProductList[productIndex] = currentProductList[productIndex].copy(quantity = newQuantity)


            val listFragment = supportFragmentManager.findFragmentById(R.id.fragment_container) as? ProductListFragment
            listFragment?.updateProductList(currentProductList)

            Toast.makeText(this, "Количество обновлено", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDeleteProduct(productId: Int) {
        AlertDialog.Builder(this)
            .setTitle("Удаление товара")
            .setMessage("Вы уверены, что хотите удалить этот товар?")
            .setPositiveButton("Удалить") { _, _ ->
                currentProductList.removeAll { it.id == productId }


                supportFragmentManager.popBackStack()


                val listFragment = supportFragmentManager.findFragmentById(R.id.fragment_container) as? ProductListFragment
                listFragment?.updateProductList(currentProductList)

                Toast.makeText(this, "Товар удален", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}