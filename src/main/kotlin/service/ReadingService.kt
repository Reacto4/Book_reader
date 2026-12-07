package service

import model.Reading
import utils.STATUS_FINISHED
import utils.STATUS_READING
import utils.STATUS_TO_READ
import utils.validStatuses

import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import utils.readTextFile
import utils.writeTextFile

class ReadingService(
    private val bookService: BookService,
    private val readerService: ReaderService
) {
    private val readings = mutableListOf<Reading>()

    private val json = Json { prettyPrint = true }
    private val filePath = "data/readings.json"

    init {
        load()
    }

    fun startReading(readerId: Int, bookId: Int): Reading {
        readerService.getById(readerId)
        bookService.getById(bookId)

        for (reading in readings) {
            if (reading.readerId == readerId && reading.bookId == bookId) {
                throw IllegalArgumentException("This reader already has this book.")
            }
        }

        val reading = Reading(nextId(), readerId, bookId, STATUS_TO_READ, 0, 0, 0)
        readings.add(reading)
        save()
        return reading
    }

    fun getAll(): List<Reading> {
        return readings
    }

    fun getById(id: Int): Reading {
        for (reading in readings) {
            if (reading.id == id) return reading
        }
        throw IllegalArgumentException("Reading not found.")
    }

    fun getReadingsOfReader(readerId: Int): List<Reading> {
        return readings.filter { it.readerId == readerId }
    }

    fun getReadingsOfBook(bookId: Int): List<Reading> {
        return readings.filter { it.bookId == bookId }
    }

    fun updateProgress(id: Int, pagesRead: Int): Reading {
        val reading = getById(id)
        val book = bookService.getById(reading.bookId)

        require(pagesRead in 0..book.pageCount) {
            "Pages read must be between 0 and ${book.pageCount}."
        }

        reading.pagesRead = pagesRead
        if (pagesRead == book.pageCount) {
            reading.status = STATUS_FINISHED
        } else {
            reading.status = if (pagesRead > 0) STATUS_READING else STATUS_TO_READ
            reading.rating = 0
        }
        save()
        return reading
    }

    fun changeStatus(id: Int, status: String): Reading {
        require(status in validStatuses) { "Status must be one of: ${validStatuses.joinToString()}." }
        val reading = getById(id)
        val book = bookService.getById(reading.bookId)

        reading.status = status
        if (status == STATUS_FINISHED) {
            reading.pagesRead = book.pageCount
        } else {
            reading.rating = 0
            if (status == STATUS_TO_READ) {
                reading.pagesRead = 0
            }
        }
        save()
        return reading
    }

    fun rate(id: Int, rating: Int): Reading {
        require(rating in 1..5) { "Rating must be between 1 and 5." }
        val reading = getById(id)
        if (reading.status != STATUS_FINISHED) {
            throw IllegalArgumentException("Only finished books can be rated.")
        }
        reading.rating = rating
        save()
        return reading
    }

    fun logMinutes(id: Int, minutes: Int): Reading {
        require(minutes > 0) { "Minutes must be greater than 0." }
        val reading = getById(id)
        reading.totalMinutes = reading.totalMinutes + minutes
        save()
        return reading
    }

    fun getTotalMinutesOfReader(readerId: Int): Int {
        var total = 0
        for (reading in readings) {
            if (reading.readerId == readerId) {
                total = total + reading.totalMinutes
            }
        }
        return total
    }

    fun deleteReading(id: Int) {
        val reading = getById(id)
        readings.remove(reading)
        save()
    }

    fun deleteReadingsOfBook(bookId: Int) {
        readings.removeAll { it.bookId == bookId }
        save()
    }

    fun deleteReadingsOfReader(readerId: Int) {
        readings.removeAll { it.readerId == readerId }
        save()
    }

    private fun nextId(): Int {
        var highest = 0
        for (reading in readings) {
            if (reading.id > highest) highest = reading.id
        }
        return highest + 1
    }

    private fun load() {
        val text = readTextFile(filePath)
        if (text.isBlank()) return
        try {
            readings.addAll(json.decodeFromString<List<Reading>>(text))
        } catch (e: Exception) {
            println("Could not read $filePath, starting with an empty list.")
        }
    }

    private fun save() {
        writeTextFile(filePath, json.encodeToString<List<Reading>>(readings))
    }
}