package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FragmentOnlyActivity : AppCompatActivity(),
    ListFragment.ListFragmentListener,
    DetailFragment.DetailFragmentListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fragment_only)


        if (savedInstanceState == null) {
            val transaction = supportFragmentManager.beginTransaction()


            val listFragment = ListFragment()
            listFragment.setListener(this)
            transaction.add(R.id.leftFragmentContainer, listFragment)


            val detailFragment = DetailFragment().apply {
                arguments = Bundle().apply {
                    putString("title", "Right Fragment")
                }
            }
            detailFragment.setListener(this)
            transaction.add(R.id.rightFragmentContainer, detailFragment)

            transaction.commit()
        }
    }

    override fun onItemSelected(item: CustomItem) {

        val detailFragment = supportFragmentManager
            .findFragmentById(R.id.rightFragmentContainer) as? DetailFragment
        detailFragment?.updateTitle("Selected: ${item.title}")

        Toast.makeText(this, "Selected: ${item.title}", Toast.LENGTH_SHORT).show()
    }

    override fun onSecondItemSelected(item: SecondItem) {
        Toast.makeText(this, "Second item: ${item.name}", Toast.LENGTH_SHORT).show()
    }

    override fun onBackButtonClicked() {

        Toast.makeText(this, "Back button clicked", Toast.LENGTH_SHORT).show()
    }

    override fun onMessageFromFragment(message: String) {
        Toast.makeText(this, "From fragment: $message", Toast.LENGTH_LONG).show()
    }
}