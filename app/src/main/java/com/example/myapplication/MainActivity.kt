package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(),
    ListFragment.ListFragmentListener,
    DetailFragment.DetailFragmentListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        if (savedInstanceState == null) {
            val transaction = supportFragmentManager.beginTransaction()
            val listFragment = ListFragment()
            listFragment.setListener(this)
            transaction.add(R.id.fragmentContainer, listFragment)
            transaction.addToBackStack(null)
            transaction.commit()
        }
    }

    override fun onItemSelected(item: CustomItem) {
        val detailFragment = DetailFragment().apply {
            arguments = Bundle().apply {
                putString("title", item.title)
            }
        }
        detailFragment.setListener(this)

        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.fragmentContainer, detailFragment)
        transaction.addToBackStack(null)
        transaction.commit()
    }

    override fun onSecondItemSelected(item: SecondItem) {
        Toast.makeText(this, "Selected: ${item.name}", Toast.LENGTH_SHORT).show()
    }

    override fun onBackButtonClicked() {
        supportFragmentManager.popBackStack()
    }

    override fun onMessageFromFragment(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}