package com.example.myapplication



import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class TabletActivity : AppCompatActivity(),
    ProductListFragment.ProductListFragmentListener,
    ProductDetailFragment.ProductDetailFragmentListener {

    private lateinit var currentProductList: MutableList<OfficeItem>
    private var currentProduct: OfficeItem? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tablet)
        setupStatusBar()
        val mobileModeButton = findViewById<Button>(R.id.mobile_mode_button)
        mobileModeButton?.setOnClickListener {
            openMobileMode()
        }

        currentProductList = createInitialProducts().toMutableList()

        if (savedInstanceState == null) {
            setupFragments()
        }
    }
    private fun setupStatusBar() {

        window.statusBarColor = getColor(R.color.primary_dark)
    }
    private fun openMobileMode() {
        AlertDialog.Builder(this)
            .setTitle("Переключение режима")
            .setMessage("Вернуться в мобильный режим? (Однопанельный интерфейс)")
            .setPositiveButton("Вернуться") { _, _ ->
                val intent = Intent(this, MainActivity::class.java)


                startActivity(intent)
                finish()
                Toast.makeText(this, "Мобильный режим активирован", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Остаться", null)
            .show()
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
            OfficeItem(5, "Степлер", "Степлер на 20 листов", 210.00, 5, categories[4])
        )
    }

    private fun setupFragments() {

        val listFragment = ProductListFragment().apply {
            setListener(this@TabletActivity)
        }


        val detailFragment = ProductDetailFragment().apply {
            arguments = Bundle().apply {
                putSerializable("product", OfficeItem(
                    0, "Выберите товар", "Нажмите на товар в списке для просмотра деталей",
                    0.0, 0, Category(0, "Нет", android.R.color.darker_gray)
                ))
            }
            setListener(this@TabletActivity)
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.left_panel, listFragment)
            .replace(R.id.right_panel, detailFragment)
            .commit()
    }

    private fun updateDetailFragment(product: OfficeItem) {
        currentProduct = product
        val fragment = ProductDetailFragment().apply {
            arguments = Bundle().apply {
                putSerializable("product", product)
            }
            setListener(this@TabletActivity)
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.right_panel, fragment)
            .commit()
    }


    override fun onProductSelected(product: OfficeItem) {
        updateDetailFragment(product)
    }

    override fun onProductLongClick(product: OfficeItem) {
        AlertDialog.Builder(this)
            .setTitle("Быстрое действие")
            .setMessage("${product.name}\nОтметить как популярный?")
            .setPositiveButton("Да") { _, _ ->
                Toast.makeText(this, "${product.name} отмечен как популярный", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Нет", null)
            .show()
    }

    override fun onCategorySelected(category: Category?) {
        Toast.makeText(this, "Фильтр по категории: ${category?.name ?: "Все"}", Toast.LENGTH_SHORT).show()
    }

    override fun onSortOptionSelected(sortOption: SortOption) {
        Toast.makeText(this, "Применена сортировка", Toast.LENGTH_SHORT).show()
    }

    override fun onShowStatistics() {
        val totalValue = currentProductList.sumOf { it.price * it.quantity }

        AlertDialog.Builder(this)
            .setTitle("Статистика")
            .setMessage("Общая стоимость товаров на складе: ${String.format("%.2f", totalValue)} ₽")
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onAddNewProduct() {
        Toast.makeText(this, "Добавление нового товара", Toast.LENGTH_SHORT).show()
    }


    override fun onBackToProducts() {

    }

    override fun onEditProduct(product: OfficeItem) {
        AlertDialog.Builder(this)
            .setTitle("Редактирование товара")
            .setMessage("Редактирование: ${product.name}")
            .setPositiveButton("Сохранить") { _, _ ->
                Toast.makeText(this, "Изменения сохранены", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    override fun onUpdateQuantity(productId: Int, newQuantity: Int) {
        val productIndex = currentProductList.indexOfFirst { it.id == productId }
        if (productIndex != -1) {
            currentProductList[productIndex] = currentProductList[productIndex].copy(quantity = newQuantity)


            val listFragment = supportFragmentManager.findFragmentById(R.id.left_panel) as? ProductListFragment
            listFragment?.updateProductList(currentProductList)


            if (currentProduct?.id == productId) {
                updateDetailFragment(currentProductList[productIndex])
            }

            Toast.makeText(this, "Количество обновлено", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDeleteProduct(productId: Int) {
        AlertDialog.Builder(this)
            .setTitle("Подтверждение")
            .setMessage("Удалить товар из базы?")
            .setPositiveButton("Удалить") { _, _ ->
                currentProductList.removeAll { it.id == productId }


                val listFragment = supportFragmentManager.findFragmentById(R.id.left_panel) as? ProductListFragment
                listFragment?.updateProductList(currentProductList)


                updateDetailFragment(OfficeItem(
                    0, "Товар удален", "Выберите другой товар из списка",
                    0.0, 0, Category(0, "Нет", android.R.color.darker_gray)
                ))

                Toast.makeText(this, "Товар удален", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}