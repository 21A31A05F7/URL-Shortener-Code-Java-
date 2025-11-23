# URL Shortener Application

A simple Java-based console application that converts long URLs into
short, unique codes and retrieves the original URLs when needed. This
project demonstrates concepts like hashing, random code generation, and
basic CRUD-like operations using Java collections.

------------------------------------------------------------------------

## 🚀 Features

-   Shortens a long URL into a unique 6-character short code
-   Retrieves the original URL using the shortened link
-   Stores data using `HashMap`
-   Menu-driven console application
-   Uses only **Core Java** (no external frameworks)

------------------------------------------------------------------------

## 🛠️ Technologies Used

-   **Java**
-   **HashMap** for in-memory storage
-   **Random** for generating short codes
-   **Scanner** for user input

------------------------------------------------------------------------

## 📂 Project Structure

    UrlShortener.java

Contains: - URL shortening logic - Random code generator - HashMap-based
storage - Console UI for interaction

------------------------------------------------------------------------

## 📌 How It Works

### 1️⃣ Generate Short URL

-   When the user enters a long URL, the program generates a **random
    6-character code**.
-   The code is mapped to the original URL using `HashMap`.
-   Returns a short URL in the format:

```{=html}
<!-- -->
```
    http://short.ly/abc123

### 2️⃣ Retrieve Original URL

-   User enters the short URL.
-   The program extracts the shortcode and searches inside the
    `HashMap`.
-   If present → returns the original URL.
-   If not found → returns `URL not found!`

------------------------------------------------------------------------

## 📖 Example Usage

    --- URL SHORTENER APPLICATION ---
    1. Shorten URL
    2. Retrieve Original URL
    3. Exit
    Enter your choice: 1
    Enter long URL: https://example.com/very/long/url
    Shortened URL: http://short.ly/Af93Ks

    Enter your choice: 2
    Enter shortened URL: http://short.ly/Af93Ks
    Original URL: https://example.com/very/long/url

------------------------------------------------------------------------

## 🧩 Class Flow

    shortenURL() → generateShortCode() → store into HashMap → return full short URL
    getOriginalURL() → extract code → search HashMap → return original URL

------------------------------------------------------------------------

## ▶️ How to Run the Application

1.  Install Java (JDK 8 or above)
2.  Save the file as `UrlShortener.java`
3.  Compile:

```{=html}
<!-- -->
```
    javac UrlShortener.java

4.  Run:

```{=html}
<!-- -->
```
    java UrlShortener

------------------------------------------------------------------------

## 🔮 Future Enhancements

-   Avoid collisions by checking if generated shortcode exists
-   Add persistent storage (MySQL or file-based)
-   Create a web version using Spring Boot
-   Add analytics (click count per short URL)
-   Custom short codes

------------------------------------------------------------------------

## 📜 License

This project is open-source and free to use.

------------------------------------------------------------------------

## ❤️ Contributing

Feel free to fork this repo and submit pull requests!
