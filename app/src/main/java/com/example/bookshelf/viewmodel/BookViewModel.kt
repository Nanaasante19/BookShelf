package com.example.bookshelf.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.data.Book
import com.example.bookshelf.data.BookDatabase
import com.example.bookshelf.data.BookRepository
import com.example.bookshelf.network.BookSearchResult
import com.example.bookshelf.network.RetrofitClient
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Manages saved books and online book searches
class BookViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = BookRepository(
        BookDatabase.getDatabase(application).bookDao()
    )

    val allBooks = repository.allBooks

    private val _searchResults =
        MutableStateFlow<List<BookSearchResult>>(emptyList())
    val searchResults = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage = _errorMessage.asStateFlow()

    // Searches for books using Open Library
    fun searchBooks(query: String) {
        if (query.isBlank() || _isLoading.value) return

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            _searchResults.value = emptyList()

            try {
                val response =
                    RetrofitClient.apiService.searchBooks(query)

                _searchResults.value = response.docs
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _errorMessage.value = "Unable to retrieve books."
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Saves a book to the local database
    fun insertBook(book: Book) {
        viewModelScope.launch {
            repository.insertBook(book)
        }
    }

    // Updates an existing saved book
    fun updateBook(book: Book) {
        viewModelScope.launch {
            repository.updateBook(book)
        }
    }

    // Removes a book from the local database
    fun deleteBook(book: Book) {
        viewModelScope.launch {
            repository.deleteBook(book)
        }
    }
}