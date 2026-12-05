import console.BookConsole
import console.MainMenu
import console.ReaderConsole
import console.ReadingConsole
import console.TimeConsole
import service.BookService
import service.ReaderService
import service.ReadingService

fun main() {
    val bookService = BookService()
    val readerService = ReaderService()
    val readingService = ReadingService(bookService, readerService)

    val bookConsole = BookConsole(bookService)
    val readerConsole = ReaderConsole(readerService)
    val readingConsole = ReadingConsole(bookService, readerService, readingService)
    val timeConsole = TimeConsole(bookService, readerService, readingService)

    val mainMenu = MainMenu(bookConsole, readerConsole, readingConsole, timeConsole)
    mainMenu.run()
}