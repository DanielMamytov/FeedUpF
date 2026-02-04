package com.example.feedupf.presentation.details

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.feedupf.R

class DetailsFragment : Fragment(R.layout.fragment_details) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val postId = arguments?.getInt("postId", -1) ?: -1
        view.findViewById<TextView>(R.id.detailsText).text = "Details screen\npostId = $postId"
    }
}
