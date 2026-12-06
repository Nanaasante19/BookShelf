package com.example.bookshelf.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Represents a book saved in the local database
@Entity(tableName = "books")
data class Book(
    @PrimaryKey
    val id: String,
    val title: String,
    val author: String,
    val coverUrl: String? = null,
    val isRead: Boolean = false
)