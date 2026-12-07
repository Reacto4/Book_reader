package console

import service.ReaderService
import utils.confirm
import utils.readInt
import utils.readNonBlank
import service.ReadingService
import utils.printHeader

class ReaderConsole(private val readerService: ReaderService,
    private val readingService: ReadingService) {

    fun run() {
        while (true) {
            printHeader("Main menu > Readers")
            println("1. Add reader")
            println("2. List all readers")
            println("3. Update reader")
            println("4. Delete reader")
            println("5. Search by name")
            println("0. Back")

            val choice = readInt("Choose: ", 0, 5)
            try {
                when (choice) {
                    1 -> addReader()
                    2 -> listReaders()
                    3 -> updateReader()
                    4 -> deleteReader()
                    5 -> searchReaders()
                    0 -> return
                }
            } catch (e: IllegalArgumentException) {
                println("Error: ${e.message}")
            }
        }
    }

    private fun addReader() {
        val name = readNonBlank("Name: ")
        val reader = readerService.addReader(name)
        println("Reader added: $reader")
    }

    private fun listReaders() {
        val readers = readerService.getAll()
        if (readers.isEmpty()) {
            println("No readers found.")
            return
        }
        for (reader in readers) {
            println(reader)
        }
    }

    private fun updateReader() {
        if (!showReaders()) return

        val id = readInt("Id of the reader to update: ", 1, Int.MAX_VALUE)
        val current = readerService.getById(id)

        println("Updating: $current")
        val name = readNonBlank("New name: ")

        val reader = readerService.updateReader(id, name)
        println("Reader updated: $reader")
    }

    private fun deleteReader() {
        if (!showReaders()) return

        val id = readInt("Id of the reader to delete: ", 1, Int.MAX_VALUE)
        val reader = readerService.getById(id)
        val readingCount = readingService.getReadingsOfReader(id).size

        var question = "Delete ${reader.name}?"
        if (readingCount > 0) {
            question = "Delete ${reader.name} and $readingCount reading entries linked to them?"
        }

        if (confirm(question)) {
            readerService.deleteReader(id)
            readingService.deleteReadingsOfReader(id)
            println("Reader deleted.")
        } else {
            println("Cancelled.")
        }
    }

    private fun showReaders(): Boolean {
        val readers = readerService.getAll()
        if (readers.isEmpty()) {
            println("No readers found.")
            return false
        }
        for (reader in readers) {
            println(reader)
        }
        return true
    }

    private fun searchReaders() {
        val text = readNonBlank("Search name: ")
        val results = readerService.searchByName(text)
        if (results.isEmpty()) {
            println("No readers found.")
            return
        }
        for (reader in results) {
            println(reader)
        }
    }

}