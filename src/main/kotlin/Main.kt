package ie.setu

import model.Book
import model.Reader
import model.ReadingStatus

fun main() {
    val book = Book(1, "Moon", "Steve", "sci-fi", 1964, 34, 25, "reading", 2)

    println(book)
    val book1 = Book(1, "Dune", "Frank Herbert", "Sci-Fi", 1965, 412)
    val reader = Reader(1, "Anna")
    val reading = ReadingStatus(1, reader.id, book.id, "Reading", 120, 0, 54)

    println(book)
    println(reader)
    println(reading)

}