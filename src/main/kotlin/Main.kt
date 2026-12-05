import service.BookService
import service.ReaderService
import service.ReadingService

fun main() {
    val bookService = BookService()
    val readerService = ReaderService()
    val readingService = ReadingService(bookService, readerService)

    bookService.addBook("Dune", "Frank Herbert", "Sci-Fi", 1965, 412)
    readerService.addReader("Anna")

    val reading = readingService.startReading(1, 1)
    println(reading)

    try {
        readingService.startReading(1, 1)
    } catch (e: IllegalArgumentException) {
        println("Error: ${e.message}")
    }

    try {
        readingService.rate(reading.id, 5)
    } catch (e: IllegalArgumentException) {
        println("Error: ${e.message}")
    }

    readingService.updateProgress(reading.id, 200)
    println(readingService.getById(reading.id))

    readingService.updateProgress(reading.id, 412)
    readingService.rate(reading.id, 5)
    readingService.logMinutes(reading.id, 45)
    readingService.logMinutes(reading.id, 30)

    println(readingService.getById(reading.id))
    println("Total minutes: ${readingService.getTotalMinutesOfReader(1)}")
}