

import model.Book
import model.Reader
import model.Reading
import service.BookService

fun main() {
    val bookService = BookService()

    bookService.addBook("Dune", "Frank Herbert", "Sci-Fi", 1965, 412)
    bookService.addBook("The Hobbit", "J.R.R. Tolkien", "Fantasy", 1937, 310)

    for (book in bookService.getAll()) println(book)

    println(bookService.searchByText("tolkien"))

    try {
        bookService.addBook("Plonti", "Nobody", "Fantasyy", 20000, -100)
    } catch (e: IllegalArgumentException) {
        println("Error: ${e.message}")
    }

}