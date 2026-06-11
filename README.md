# Movino (Movie & Series Android Application)

**Movino** is a native Android application designed to browse, search, and discover movies and series using a remote REST API. This project was developed as the **Capstone Project** during the **Cupcake 6 Intensive Internship Program** at Part Software Company.

The primary focus of this project was to implement modern Android development practices, clean architecture, and clean code principles in a practical, real-world scenario.

---

## 🚀 Features

* **Dynamic Home Screen:** Displays trending, top-rated, and recently released movies and series fetched directly from the API.
* **Genre-Based Categorization:** Allows users to filter and explore content based on specific genres (e.g., Action, Drama, Sci-Fi).
* **Live Search Functionality:** An optimized search bar that queries the remote API to find specific titles instantly.
* **Detailed Content View:** Displays comprehensive information for each title, including posters, release dates, ratings, and a brief synopsis.

---

## 🛠 Tech Stack & Architecture

The application is built using the industry-standard Android development stack:

* **Language:** Kotlin
* **Architecture:** MVVM (Model-View-ViewModel) pattern for clear separation of concerns and maintainability.
* **Asynchronous Programming:** Kotlin Coroutines & Flow for handling background network operations smoothly.
* **Networking:** Retrofit & OkHttp for REST API consumption and JSON parsing.
* **Image Loading:** Coil (or Glide - *Note: update this based on what you used*) for efficient and cached image loading.
* **Dependency Injection:** Hilt (or Koin - *Note: update this based on what you used*) for decoupled and testable components.
* **UI Components:** ViewBinding / Material Design components.

---

## 📦 Installation & Setup

To run this project locally, clone the repository and open it in Android Studio:

1. Clone the repository:
   ```bash
   git clone [https://github.com/setarehashempour/Movino-App.git](https://github.com/setarehashempour/Movino-App.git)
