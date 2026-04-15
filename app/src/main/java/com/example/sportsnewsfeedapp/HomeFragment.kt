package com.example.sportsnewsfeedapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    private lateinit var newsAdapter: NewsAdapter
    private val allNews = NewsRepository.newsList
    private val featuredNews = allNews.filter { it.featured }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etSearch = view.findViewById<EditText>(R.id.etSearch)
        val rvFeatured = view.findViewById<RecyclerView>(R.id.rvFeatured)
        val rvLatest = view.findViewById<RecyclerView>(R.id.rvLatest)
        val btnBookmarks = view.findViewById<Button>(R.id.btnGoBookmarks)

        rvFeatured.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvFeatured.adapter = FeaturedAdapter(featuredNews) { item ->
            openDetail(item)
        }

        newsAdapter = NewsAdapter(allNews) { item ->
            openDetail(item)
        }

        rvLatest.layoutManager = LinearLayoutManager(requireContext())
        rvLatest.adapter = newsAdapter

        btnBookmarks.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_bookmarksFragment)
        }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim().lowercase()
                val filtered = allNews.filter {
                    it.title.lowercase().contains(query) ||
                            it.category.lowercase().contains(query)
                }
                newsAdapter.updateList(filtered)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun openDetail(item: NewsItem) {
        findNavController().navigate(
            R.id.action_homeFragment_to_detailFragment,
            bundleOf("newsId" to item.id)
        )
    }
}
