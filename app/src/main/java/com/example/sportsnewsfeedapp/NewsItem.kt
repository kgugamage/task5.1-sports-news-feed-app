package com.example.sportsnewsfeedapp

data class NewsItem(
    val id: Int,
    val title: String,
    val category: String,
    val description: String,
    val imageResId: Int,
    val featured: Boolean
)
