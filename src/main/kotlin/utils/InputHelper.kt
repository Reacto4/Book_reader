package utils

fun readInt(prompt: String, min: Int, max: Int): Int {
    while (true) {
        print(prompt)
        val text = readln().trim()
        try {
            val number = text.toInt()
            if (number in min..max) {
                return number
            }
            println("Please enter a number between $min and $max.")
        } catch (e: NumberFormatException) {
            println("That is not a number, try again.")
        }
    }
}

fun readNonBlank(prompt: String): String {
    while (true) {
        print(prompt)
        val text = readln().trim()
        if (text.isNotEmpty()) {
            return text
        }
        println("This cannot be empty.")
    }
}

fun readChoice(prompt: String, options: List<String>): String {
    println(prompt)
    for (i in options.indices) {
        println("${i + 1}. ${options[i]}")
    }
    val choice = readInt("Choose: ", 1, options.size)
    return options[choice - 1]
}

fun confirm(prompt: String): Boolean {
    while (true) {
        print("$prompt (y/n): ")
        val answer = readln().trim().lowercase()
        if (answer == "y") return true
        if (answer == "n") return false
        println("Please type y or n.")
    }
}