package com.example.bookshelf.network

import com.google.gson.annotations.SerializedName

// Represents the search results returned by Open Library
data class BookSearchResponse(
    val docs: List<BookSearchResult>
)

// Represents an individual book from the API
data class BookSearchResult(
    val key: String,
    val title: String,

    @SerializedName("author_name")
    val authors: List<String>? = null,

    @SerializedName("cover_i")
    val coverId: Int? = null,

    @SerializedName("first_publish_year")
    val publishYear: Int? = null
)