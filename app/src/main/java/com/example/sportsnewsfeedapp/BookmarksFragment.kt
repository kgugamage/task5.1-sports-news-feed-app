package com.example.sportsnewsfeedapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BookmarksFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_bookmarks, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val rvBookmarks = view.findViewById<RecyclerView>(R.id.rvBookmarks)
        val tvEmpty = view.findViewById<TextView>(R.id.tvEmpty)
        val btnBack = view.findViewById<Button>(R.id.btnBackFromBookmarks)

        val bookmarks = BookmarkStorage.getBookmarkedNews(requireContext())

        if (bookmarks.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
        } else {
            tvEmpty.visibility = View.GONE
        }

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        rvBookmarks.layoutManager = LinearLayoutManager(requireContext())
        rvBookmarks.adapter = NewsAdapter(bookmarks) { item ->
            findNavController().navigate(
                R.id.action_bookmarksFragment_to_detailFragment,
                bundleOf("newsId" to item.id)
            )
        }
    }
}
