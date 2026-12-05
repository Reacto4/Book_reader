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

fun readOptionalText(prompt: String, current: String): String {
    print("$prompt [$current]: ")
    val text = readln().trim()
    return if (text.isEmpty()) current else text
}

fun readOptionalInt(prompt: String, current: Int, min: Int, max: Int): Int {
    while (true) {
        print("$prompt [$current]: ")
        val text = readln().trim()
        if (text.isEmpty()) {
            return current
        }
        try {
            val number = text.toInt()
            if (number >= min && number <= max) {
                return number
            }
            println("Please enter a number between $min and $max.")
        } catch (e: NumberFormatException) {
            println("That is not a number, try again.")
        }
    }
}

fun readOptionalChoice(prompt: String, options: List<String>, current: String): String {
    println(prompt)
    for (i in options.indices) {
        println("${i + 1}. ${options[i]}")
    }
    while (true) {
        print("Choose (Enter keeps $current): ")
        val text = readln().trim()
        if (text.isEmpty()) {
            return current
        }
        try {
            val choice = text.toInt()
            if (choice >= 1 && choice <= options.size) {
                return options[choice - 1]
            }
            println("Please enter a number between 1 and ${options.size}.")
        } catch (e: NumberFormatException) {
            println("That is not a number, try again.")
        }
    }
}