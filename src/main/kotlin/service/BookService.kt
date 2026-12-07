package service

import model.Book
import utils.validGenres
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import utils.readTextFile
import utils.writeTextFile

class BookService {
    private val books = mutableListOf<Book>()
    private val json = Json { prettyPrint = true }
    private val filePath = "data/books.json"

    init {
        load()
    }

    fun addBook(title: String, author: String, genre: String, year: Int, pageCount: Int): Book {
        validate(title, author, genre, year, pageCount)
        val book = Book(nextId(), title.trim(), author.trim(), genre, year, pageCount)
        books.add(book)
        save()
        return book
    }

    fun getAll(): List<Book> {
        return books
    }

    fun getById(id: Int): Book {
        for (book in books) {
            if (book.id == id) return book
        }
        throw IllegalArgumentException("Book not found.")
    }

    fun updateBook(id: Int, title: String, author: String, genre: String, year: Int, pageCount: Int): Book {
        validate(title, author, genre, year, pageCount)
        val book = getById(id)
        book.title = title.trim()
        book.author = author.trim()
        book.genre = genre
        book.year = year
        book.pageCount = pageCount
        save()
        return book
    }

    fun deleteBook(id: Int) {
        val book = getById(id)
        books.remove(book)
        save()
    }

    fun searchByText(text: String): List<Book> {
        return books.filter {
            it.title.contains(text, ignoreCase = true) || it.author.contains(text, ignoreCase = true)
        }
    }

    fun filterByGenre(genre: String): List<Book> {
        return books.filter { it.genre == genre }
    }

    private fun validate(title: String, author: String, genre: String, year: Int, pageCount: Int) {
        require(title.isNotBlank()) { "Title cannot be blank." }
        require(author.isNotBlank()) { "Author cannot be blank." }
        require(genre in validGenres) { "Genre must be one of: ${validGenres.joinToString()}." }
        require(year in 1000..2026) { "Year must be between 1000 and 2026." }
        require(pageCount > 0) { "Page count must be greater than 0." }
    }

    private fun nextId(): Int {
        var highest = 0
        for (book in books) {
            if (book.id > highest) highest = book.id
        }
        return highest + 1
    }

    private fun load() {
        val text = readTextFile(filePath)
        if (text.isBlank()) return
        try {
            books.addAll(json.decodeFromString<List<Book>>(text))
        } catch (e: Exception) {
            println("Could not read $filePath, starting with an empty list.")
        }
    }

    private fun save() {
        writeTextFile(filePath, json.encodeToString<List<Book>>(books))
    }
}