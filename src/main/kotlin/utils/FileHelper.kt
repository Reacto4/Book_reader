package utils

import java.io.File

fun readTextFile(path: String): String {
    val file = File(path)
    if (!file.exists()) {
        return ""
    }
    return file.readText()
}

fun writeTextFile(path: String, text: String) {
    File("data").mkdirs()
    File(path).writeText(text)
}