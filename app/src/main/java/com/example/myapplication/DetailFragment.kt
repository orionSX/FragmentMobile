package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetailFragment : Fragment() {

    interface DetailFragmentListener {
        fun onBackButtonClicked()
        fun onMessageFromFragment(message: String)
    }

    private var listener: DetailFragmentListener? = null
    private lateinit var titleTextView: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        titleTextView = view.findViewById(R.id.titleTextView)
        val messageButton = view.findViewById<Button>(R.id.messageButton)
        val backButton = view.findViewById<Button>(R.id.backButton)

        arguments?.getString("title")?.let {
            titleTextView.text = it
        }

        backButton.setOnClickListener {
            listener?.onBackButtonClicked()
        }

        messageButton.setOnClickListener {
            listener?.onMessageFromFragment("Message from DetailFragment at ${System.currentTimeMillis()}")
        }
    }

    fun updateTitle(newTitle: String) {
        if (::titleTextView.isInitialized) {
            titleTextView.text = newTitle
        }
    }

    override fun onAttach(context: android.content.Context) {
        super.onAttach(context)

        if (context is DetailFragmentListener) {
            listener = context
        }
    }
    fun setListener(listener: DetailFragmentListener) {
        this.listener = listener
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }
}