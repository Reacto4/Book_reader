package console

import model.Reading
import service.BookService
import service.ReaderService
import service.ReadingService
import utils.STATUS_FINISHED
import utils.STATUS_READING
import utils.confirm
import utils.printHeader
import utils.readChoice
import utils.readInt
import utils.validStatuses

class ReadingConsole(
    private val bookService: BookService,
    private val readerService: ReaderService,
    private val readingService: ReadingService
) {

    fun run() {
        while (true) {
            printHeader("Main menu > Reading")
            println("1. Add a book to a reader")
            println("2. Show a reader's books")
            println("3. Update status / pages / rating")
            println("4. Remove a book from a reader")
            println("0. Back")

            val choice = readInt("Choose: ", 0, 4)
            try {
                when (choice) {
                    1 -> addBookToReader()
                    2 -> showReadersBooks()
                    3 -> updateReading()
                    4 -> removeReading()
                    0 -> return
                }
            } catch (e: IllegalArgumentException) {
                println("Error: ${e.message}")
            }
        }
    }

    private fun addBookToReader() {
        val readerId = pickReaderId()
        val bookId = pickBookId()
        val reading = readingService.startReading(readerId, bookId)
        println("Added: ${describe(reading)}")
    }

    private fun showReadersBooks() {
        val readerId = pickReaderId()
        val readings = readingService.getReadingsOfReader(readerId)
        if (readings.isEmpty()) {
            println("This reader has no books yet.")
            return
        }
        for (reading in readings) {
            println(describe(reading))
        }
    }

    private fun updateReading() {
        val readerId = pickReaderId()
        val readingId = pickReadingId(readerId)
        val reading = readingService.getById(readingId)

        var updated = reading
        val field = readChoice("What do you want to update?", listOf("Status", "Pages read", "Rating"))

        when (field) {
            "Status" -> {
                val status = readChoice("New status:", validStatuses)
                updated = readingService.changeStatus(readingId, status)
            }
            "Pages read" -> {
                val book = bookService.getById(reading.bookId)
                val pages = readInt("Pages read (0-${book.pageCount}): ", 0, book.pageCount)
                updated = readingService.updateProgress(readingId, pages)
            }
            "Rating" -> {
                val rating = readInt("Rating (1-5): ", 1, 5)
                updated = readingService.rate(readingId, rating)
            }
        }

        println("Updated: ${describe(updated)}")
    }

    private fun removeReading() {
        val readerId = pickReaderId()
        val readingId = pickReadingId(readerId)
        val reading = readingService.getById(readingId)

        if (confirm("Remove: ${describe(reading)}?")) {
            readingService.deleteReading(readingId)
            println("Removed.")
        } else {
            println("Cancelled.")
        }
    }

    private fun pickReaderId(): Int {
        val readers = readerService.getAll()
        if (readers.isEmpty()) {
            throw IllegalArgumentException("No readers found. Add a reader first.")
        }
        for (reader in readers) {
            println(reader)
        }
        val id = readInt("Reader id: ", 1, Int.MAX_VALUE)
        return readerService.getById(id).id
    }

    private fun pickBookId(): Int {
        val books = bookService.getAll()
        if (books.isEmpty()) {
            throw IllegalArgumentException("No books found. Add a book first.")
        }
        for (book in books) {
            println(book)
        }
        val id = readInt("Book id: ", 1, Int.MAX_VALUE)
        return bookService.getById(id).id
    }

    private fun pickReadingId(readerId: Int): Int {
        val readings = readingService.getReadingsOfReader(readerId)
        if (readings.isEmpty()) {
            throw IllegalArgumentException("This reader has no books yet.")
        }
        for (reading in readings) {
            println("[${reading.id}] ${describe(reading)}")
        }
        val id = readInt("Reading id: ", 1, Int.MAX_VALUE)
        val reading = readingService.getById(id)
        require(reading.readerId == readerId) { "That entry does not belong to this reader." }
        return id
    }

    private fun describe(reading: Reading): String {
        val reader = readerService.getById(reading.readerId)
        val book = bookService.getById(reading.bookId)
        val percent = reading.pagesRead * 100 / book.pageCount

        return if (reading.status == STATUS_FINISHED) {
            val ratingText = if (reading.rating == 0) "not rated" else "rated ${reading.rating}/5"
            "${reader.name} finished \"${book.title}\" ($ratingText)"
        } else if (reading.status == STATUS_READING) {
            "${reader.name} is reading \"${book.title}\" (${reading.pagesRead}/${book.pageCount} pages, $percent%)"
        } else {
            "${reader.name} wants to read \"${book.title}\""
        }
    }
}