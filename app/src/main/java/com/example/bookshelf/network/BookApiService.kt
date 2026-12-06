package com.example.bookshelf.network

import retrofit2.http.GET
import retrofit2.http.Query

// Retrieves book search results from Open Library
interface BookApiService {

    @GET("search.json")
    suspend fun searchBooks(
        @Query("q") query: String
    ): BookSearchResponse
}