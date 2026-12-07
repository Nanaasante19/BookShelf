package com.example.bookshelf.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bookshelf.viewmodel.BookViewModel
import com.example.bookshelf.data.Book
import coil.compose.AsyncImage

// Displays the online book search screen
@Composable
fun BookSearchScreen(viewModel: BookViewModel) {

    var query by remember { mutableStateOf("") }

    val results by viewModel.searchResults.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Discover Books",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Search for a book") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.searchBooks(query) },
            enabled = query.isNotBlank() && !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            CircularProgressIndicator()
        }

        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(results) { book ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        // Displays the book cover when available
                        if (book.coverId != null) {
                            AsyncImage(
                                model = "https://covers.openlibrary.org/b/id/${book.coverId}-M.jpg",
                                contentDescription = "Cover of ${book.title}",
                                modifier = Modifier
                                    .width(100.dp)
                                    .height(150.dp)
                            )

                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        Text(
                            text = book.title,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = book.authors?.joinToString(", ")
                                ?: "Unknown author"
                        )

                        Text(
                            text = "Published: ${
                                book.publishYear ?: "Unknown"
                            }"
                        )
                        // Saves the selected book to the local database
                        Button(
                            onClick = {
                                viewModel.insertBook(
                                    Book(
                                        id = book.key,
                                        title = book.title,
                                        author = book.authors?.joinToString(", ")
                                            ?: "Unknown author",
                                        coverUrl = book.coverId?.let {
                                            "https://covers.openlibrary.org/b/id/$it-M.jpg"
                                        },
                                        isRead = false
                                    )
                                )
                            }
                        ) {
                            Text("Save Book")
                        }
                    }
                }
            }
        }
    }
}