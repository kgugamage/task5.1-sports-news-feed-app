package com.example.sportsnewsfeedapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val newsId = arguments?.getInt("newsId", -1) ?: -1
        val item = NewsRepository.getById(newsId)

        if (item == null) {
            Toast.makeText(requireContext(), "Story not found", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
            return
        }

        val image = view.findViewById<ImageView>(R.id.detailImage)
        val title = view.findViewById<TextView>(R.id.detailTitle)
        val category = view.findViewById<TextView>(R.id.detailCategory)
        val description = view.findViewById<TextView>(R.id.detailDescription)
        val btnBookmark = view.findViewById<Button>(R.id.btnBookmark)
        val btnBack = view.findViewById<Button>(R.id.btnBackFromDetail)
        val rvRelated = view.findViewById<RecyclerView>(R.id.rvRelated)

        image.setImageResource(item.imageResId)
        title.text = item.title
        category.text = item.category
        description.text = item.description

        btnBookmark.setOnClickListener {
            BookmarkStorage.saveBookmark(requireContext(), item.id)
            Toast.makeText(requireContext(), "Bookmarked", Toast.LENGTH_SHORT).show()
        }

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        val related = NewsRepository.newsList.filter {
            it.category == item.category && it.id != item.id
        }

        rvRelated.layoutManager = LinearLayoutManager(requireContext())
        rvRelated.adapter = NewsAdapter(related) { clickedItem ->
            findNavController().navigate(
                R.id.detailFragment,
                bundleOf("newsId" to clickedItem.id)
            )
        }
    }
}
