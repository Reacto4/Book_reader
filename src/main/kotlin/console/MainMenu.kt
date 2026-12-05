package console

import utils.readInt

class MainMenu(
    private val bookConsole: BookConsole,
    private val readerConsole: ReaderConsole
) {

    fun run() {
        while (true) {
            println()
            println("=============================")
            println("   FAMILY BOOK TRACKER")
            println("=============================")
            println("1. Books")
            println("2. Readers")
            println("0. Exit")

            when (readInt("Choose: ", 0, 2)) {
                1 -> bookConsole.run()
                2 -> readerConsole.run()
                0 -> {
                    println("Goodbye!")
                    return
                }
            }
        }
    }
}