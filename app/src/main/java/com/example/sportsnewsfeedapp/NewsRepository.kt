package com.example.sportsnewsfeedapp

object NewsRepository {
    val newsList = listOf(
        NewsItem(
            1,
            "Football Final Ends in Dramatic Penalties",
            "Football",
            "A tense final ended in a penalty shootout after both teams stayed level through extra time.",
            android.R.drawable.ic_menu_gallery,
            true
        ),
        NewsItem(
            2,
            "Cricket Captain Scores Record Century",
            "Cricket",
            "The captain led from the front with a match-winning century in a dominant performance.",
            android.R.drawable.ic_menu_gallery,
            true
        ),
        NewsItem(
            3,
            "Basketball Team Wins Fifth Straight Game",
            "Basketball",
            "Strong defense and late scoring helped the team continue its winning streak.",
            android.R.drawable.ic_menu_gallery,
            true
        ),
        NewsItem(
            4,
            "Football Club Signs New Striker",
            "Football",
            "The club announced a new signing ahead of the weekend fixture.",
            android.R.drawable.ic_menu_gallery,
            false
        ),
        NewsItem(
            5,
            "Cricket Series Decider Set for Sunday",
            "Cricket",
            "Both teams are level, setting up a decisive final match in the series.",
            android.R.drawable.ic_menu_gallery,
            false
        ),
        NewsItem(
            6,
            "Basketball Star Returns from Injury",
            "Basketball",
            "Fans welcomed the return of the star player after several weeks out.",
            android.R.drawable.ic_menu_gallery,
            false
        )
    )

    fun getById(id: Int): NewsItem? = newsList.find { it.id == id }
}
