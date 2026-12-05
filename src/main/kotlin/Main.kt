

import service.ReaderService

fun main() {
    val readerService = ReaderService()

    readerService.addReader("Anna")
    readerService.addReader("Tom")

    for (reader in readerService.getAll()) println(reader)

    try {
        readerService.addReader("anna")
    } catch (e: IllegalArgumentException) {
        println("Error: ${e.message}")
    }

    readerService.updateReader(2, "Thomas")
    println(readerService.getById(2))
}