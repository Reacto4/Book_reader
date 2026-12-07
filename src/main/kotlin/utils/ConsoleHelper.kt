package utils

fun printHeader(title: String) {
    val line = "=".repeat(title.length + 4)
    println()
    println(line)
    println("  $title")
    println(line)
}