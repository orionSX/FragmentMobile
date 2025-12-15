package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListFragment : Fragment() {

    interface ListFragmentListener {
        fun onItemSelected(item: CustomItem)
        fun onSecondItemSelected(item: SecondItem)
    }

    private var listener: ListFragmentListener? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())


        val items = listOf(
            CustomItem("Item 1", "First item", "Info 1", android.R.drawable.ic_menu_add),
            CustomItem("Item 2", "Second item", "Info 2", android.R.drawable.ic_menu_delete),
            CustomItem("Item 3", "Third item", "Info 3", android.R.drawable.ic_menu_edit)
        )

        recyclerView.adapter = CustomAdapter(items) { item ->
            listener?.onItemSelected(item)
        }
    }

    override fun onAttach(context: android.content.Context) {
        super.onAttach(context)

        if (context is ListFragmentListener) {
            listener = context
        }
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }
    fun setListener(listener: ListFragmentListener) {
        this.listener = listener
    }
}