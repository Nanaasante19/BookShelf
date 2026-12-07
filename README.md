# BookShelf

## Project Overview
BookShelf is an Android application developed for CMP 431.
The application allows users to discover books online,
save books to a personal library, and track their reading progress.

## Features
- Search for books using the Open Library API.
- Display book titles, authors, publication years, and cover images.
- Save books to a personal library.
- Mark saved books as read or unread.
- Delete books from the library.
- Store saved books locally using Room.
- Navigate between the Search and Library screens.

## Technologies Used
- Kotlin
- Jetpack Compose
- Material 3
- Room Database
- Retrofit
- Coil
- ViewModel
- Kotlin Coroutines
- Open Library API

## Project Structure
- data: Database, entities, DAO, and repository.
- network: API service, Retrofit client, and response models.
- screens: Search and saved books screens.
- viewmodel: Application state and data operations.
- ui.theme: Application styling and theme.

## How to Run
1. Clone the GitHub repository.
2. Open the project in Android Studio.
3. Allow Gradle to synchronize the dependencies.
4. Select an Android emulator or physical device.
5. Click Run to launch the application.

An internet connection is required for online book searches
and downloading book cover images.

## Testing
The application was manually tested for book searches,
saving books, updating reading status, deleting books,
local data persistence, navigation, and cover image loading.
