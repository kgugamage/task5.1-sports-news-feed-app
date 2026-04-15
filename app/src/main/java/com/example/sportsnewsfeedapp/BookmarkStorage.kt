package com.example.sportsnewsfeedapp

import android.content.Context
import org.json.JSONArray

object BookmarkStorage {
    private const val PREF_NAME = "bookmarks_pref"
    private const val KEY_IDS = "bookmark_ids"

    fun saveBookmark(context: Context, id: Int) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val current = getBookmarkIds(context).toMutableSet()
        current.add(id)
        val jsonArray = JSONArray()
        current.forEach { jsonArray.put(it) }
        prefs.edit().putString(KEY_IDS, jsonArray.toString()).apply()
    }

    fun getBookmarkIds(context: Context): Set<Int> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_IDS, "[]") ?: "[]"
        val array = JSONArray(json)
        val ids = mutableSetOf<Int>()
        for (i in 0 until array.length()) {
            ids.add(array.getInt(i))
        }
        return ids
    }

    fun getBookmarkedNews(context: Context): List<NewsItem> {
        val ids = getBookmarkIds(context)
        return NewsRepository.newsList.filter { it.id in ids }
    }
}
