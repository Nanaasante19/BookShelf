package com.example.bookshelf.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bookshelf.viewmodel.BookViewModel
import coil.compose.AsyncImage

@Composable
fun SavedBooksScreen(viewModel: BookViewModel) {

    // Observes books saved in the local database
    val books by viewModel.allBooks.collectAsState(
        initial = emptyList()
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "My Library",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (books.isEmpty()) {
            Text("Your library is empty")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(books, key = { it.id }) { book ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            // Displays the saved book cover when available
                            if (book.coverUrl != null) {
                                AsyncImage(
                                    model = book.coverUrl,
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

                            Text(text = book.author)

                            // Updates the reading status
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = book.isRead,
                                    onCheckedChange = { checked ->
                                        viewModel.updateBook(
                                            book.copy(isRead = checked)
                                        )
                                    }
                                )

                                Text(
                                    if (book.isRead) "Read"
                                    else "Not Read"
                                )
                            }

                            // Removes the book from the library
                            TextButton(
                                onClick = {
                                    viewModel.deleteBook(book)
                                }
                            ) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}