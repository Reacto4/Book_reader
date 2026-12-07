package console

import service.BookService
import service.ReaderService
import service.ReadingService
import utils.readInt

class TimeConsole(
    private val bookService: BookService,
    private val readerService: ReaderService,
    private val readingService: ReadingService
) {

    fun logTime() {
        val readers = readerService.getAll()
        if (readers.isEmpty()) {
            println("No readers found. Add a reader first.")
            return
        }
        for (reader in readers) {
            println(reader)
        }
        val readerId = readInt("Reader id: ", 1, readers.size)
        val reader = readerService.getById(readerId)

        val readings = readingService.getReadingsOfReader(readerId)
        if (readings.isEmpty()) {
            println("${reader.name} has no books yet.")
            return
        }
        for (reading in readings) {
            val book = bookService.getById(reading.bookId)
            println("[${reading.id}] \"${book.title}\" - ${reading.totalMinutes} min so far")
        }

        val readingId = readInt("Reading id: ", 1, Int.MAX_VALUE)
        val chosen = readingService.getById(readingId)
        require(chosen.readerId == readerId) { "That entry does not belong to this reader." }

        val minutes = readInt("Minutes read today: ", 1, 1440)
        val updated = readingService.logMinutes(readingId, minutes)

        val book = bookService.getById(updated.bookId)
        println("Logged. ${reader.name} has read \"${book.title}\" for ${updated.totalMinutes} minutes in total.")
    }

    fun showStats() {
        val readers = readerService.getAll()
        if (readers.isEmpty()) {
            println("No readers found.")
            return
        }

        println("--- READERS AND THEIR BOOKS ---")
        for (reader in readers) {
            println(reader.name)
            val readings = readingService.getReadingsOfReader(reader.id)
            if (readings.isEmpty()) {
                println("   no books yet")
            }
            for (reading in readings) {
                val book = bookService.getById(reading.bookId)
                val percent = reading.pagesRead * 100 / book.pageCount
                println("   \"${book.title}\" - ${reading.pagesRead}/${book.pageCount} pages ($percent%) - ${reading.status}")
            }
        }

        var familyMinutes = 0
        println("--- READING TIME ---")
        for (reader in readers) {
            val minutes = readingService.getTotalMinutesOfReader(reader.id)
            familyMinutes = familyMinutes + minutes
            println("${reader.name}: ${"%.1f".format(minutes / 60.0)} hours ($minutes min)")
        }
        println("Family total: ${"%.1f".format(familyMinutes / 60.0)} hours ($familyMinutes min)")

    }
}