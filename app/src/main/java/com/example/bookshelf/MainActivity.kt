package com.example.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.screens.BookSearchScreen
import com.example.bookshelf.screens.SavedBooksScreen
import com.example.bookshelf.ui.theme.BookShelfTheme
import com.example.bookshelf.viewmodel.BookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BookShelfTheme {
                BookShelfApp()
            }
        }
    }
}

@Composable
fun BookShelfApp(
    bookViewModel: BookViewModel = viewModel()
) {
    // Keeps track of the selected screen
    var selectedScreen by rememberSaveable {
        mutableStateOf(0)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedScreen == 0,
                    onClick = { selectedScreen = 0 },
                    icon = { Text("🔍") },
                    label = { Text("Search") }
                )

                NavigationBarItem(
                    selected = selectedScreen == 1,
                    onClick = { selectedScreen = 1 },
                    icon = { Text("📚") },
                    label = { Text("Library") }
                )
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Displays the selected screen
            when (selectedScreen) {
                0 -> BookSearchScreen(bookViewModel)
                1 -> SavedBooksScreen(bookViewModel)
            }
        }
    }
}