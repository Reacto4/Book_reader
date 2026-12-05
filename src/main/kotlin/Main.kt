package ie.setu

import model.Book
import model.Reader
import model.Reading

fun main() {
    val book = Book(1, "Dune", "Frank Herbert", "Sci-Fi", 1965, 412)
    val reader = Reader(1, "Anna")
    val reading = Reading(1, reader.id, book.id, "Reading", 120, 0, 45)

    println(book)
    println(reader)
    println(reading)

}