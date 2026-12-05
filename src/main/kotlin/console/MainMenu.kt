package console

import utils.readInt

class MainMenu(
    private val bookConsole: BookConsole,
    private val readerConsole: ReaderConsole,
    private val readingConsole: ReadingConsole,
    private val timeConsole: TimeConsole
) {

    fun run() {
        while (true) {
            println()
            println("=============================")
            println("   FAMILY BOOK TRACKER")
            println("=============================")
            println("1. Books")
            println("2. Readers")
            println("3. Reading")
            println("4. Log reading time")
            println("5. Stats")
            println("0. Exit")

            val choice = readInt("Choose: ", 0, 5)
            try {
                when (choice) {
                    1 -> bookConsole.run()
                    2 -> readerConsole.run()
                    3 -> readingConsole.run()
                    4 -> timeConsole.logTime()
                    5 -> timeConsole.showStats()
                    0 -> {
                        println("Goodbye!")
                        return
                    }
                }
            } catch (e: IllegalArgumentException) {
                println("Error: ${e.message}")
            }
        }
    }
}