

import console.BookConsole
import service.BookService

fun main() {
    val bookService = BookService()
    val bookConsole = BookConsole(bookService)
    bookConsole.run()
}