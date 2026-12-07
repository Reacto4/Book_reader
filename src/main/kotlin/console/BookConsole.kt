package console

import service.BookService
import utils.confirm
import utils.readChoice
import utils.readInt
import utils.readNonBlank
import utils.validGenres
import service.ReadingService

/* import utils.readOptionalChoice
import utils.readOptionalInt
import utils.readOptionalText */
import model.Book
import utils.printHeader

class BookConsole(private val bookService: BookService,
private val readingService: ReadingService
) {

    fun run() {
        while (true) {
            printHeader("Main menu > Books")
            println("1. Add book")
            println("2. List all books")
            println("3. Update book")
            println("4. Delete book")
            println("5. Search by title or author")
            println("6. Filter by genre")
            println("0. Back")

            val choice = readInt("Choose: ", 0, 6)
            try {
                when (choice) {
                    1 -> addBook()
                    2 -> listBooks()
                    3 -> updateBook()
                    4 -> deleteBook()
                    5 -> searchBooks()
                    6 -> filterByGenre()
                    0 -> return
                }
            } catch (e: IllegalArgumentException) {
                println("Error: ${e.message}")
            }
        }
    }

    private fun addBook() {
        val title = readNonBlank("Title: ")
        val author = readNonBlank("Author: ")
        val genre = readChoice("Genre:", validGenres)
        val year = readInt("Year: ", 1000, 2026)
        val pageCount = readInt("Page count: ", 1, 10000)

        val book = bookService.addBook(title, author, genre, year, pageCount)
        println("Book added: $book")
    }

    private fun listBooks() {
        val books = bookService.getAll()
        if (books.isEmpty()) {
            println("No books found.")
            return
        }
        for (book in books) {
            println(book)
        }
    }

    private fun updateBook() {
        if (!showBooks()) return

        val id = readInt("Id of the book to update: ", 1, Int.MAX_VALUE)
        val current = bookService.getById(id)

        var title = current.title
        var author = current.author
        var genre = current.genre
        var year = current.year
        var pageCount = current.pageCount

        val field = readChoice(
            "What do you want to update?",
            listOf("Title", "Author", "Genre", "Year", "Page count")
        )

        when (field) {
            "Title" -> title = readNonBlank("New title: ")
            "Author" -> author = readNonBlank("New author: ")
            "Genre" -> genre = readChoice("New genre:", validGenres)
            "Year" -> year = readInt("New year: ", 1000, 2026)
            "Page count" -> pageCount = readInt("New page count: ", 1, 10000)
        }

        val book = bookService.updateBook(id, title, author, genre, year, pageCount)
        println("Book updated: $book")
    }

    private fun deleteBook() {
        if (!showBooks()) return

        val id = readInt("Id of the book to delete: ", 1, Int.MAX_VALUE)
        val book = bookService.getById(id)
        val readingCount = readingService.getReadingsOfBook(id).size

        var question = "Delete \"${book.title}\"?"
        if (readingCount > 0) {
            question = "Delete \"${book.title}\" and $readingCount reading entries linked to it?"
        }

        if (confirm(question)) {
            bookService.deleteBook(id)
            readingService.deleteReadingsOfBook(id)
            println("Book deleted.")
        } else {
            println("Cancelled.")
        }
    }

    private fun showBooks(): Boolean {
        val books = bookService.getAll()
        if (books.isEmpty()) {
            println("No books found.")
            return false
        }
        for (book in books) {
            println(book)
        }
        return true
    }

    private fun searchBooks() {
        val text = readNonBlank("Search title or author: ")
        printBooks(bookService.searchByText(text))
    }

    private fun filterByGenre() {
        val genre = readChoice("Filter by genre:", validGenres)
        printBooks(bookService.filterByGenre(genre))
    }

    private fun printBooks(books: List<Book>) {
        if (books.isEmpty()) {
            println("No books found.")
            return
        }
        for (book in books) {
            println(book)
        }
    }

}