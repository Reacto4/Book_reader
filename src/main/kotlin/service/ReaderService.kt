package service

import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import model.Reader
import utils.readTextFile
import utils.writeTextFile

class ReaderService {
    private val readers = mutableListOf<Reader>()
    private val json = Json { prettyPrint = true }
    private val filePath = "data/readers.json"

    init {
        load()
    }

    fun addReader(name: String): Reader {
        validate(name)
        checkDuplicate(name, 0)
        val reader = Reader(nextId(), name.trim())
        readers.add(reader)
        save()
        return reader
    }

    fun getAll(): List<Reader> {
        return readers
    }

    fun getById(id: Int): Reader {
        for (reader in readers) {
            if (reader.id == id) return reader
        }
        throw IllegalArgumentException("Reader not found.")
    }

    fun updateReader(id: Int, name: String): Reader {
        validate(name)
        val reader = getById(id)
        checkDuplicate(name, id)
        reader.name = name.trim()
        save()
        return reader
    }

    fun deleteReader(id: Int) {
        val reader = getById(id)
        readers.remove(reader)
        save()
    }

    fun searchByName(text: String): List<Reader> {
        return readers.filter { it.name.contains(text, ignoreCase = true) }
    }

    private fun validate(name: String) {
        require(name.isNotBlank()) { "Name cannot be blank." }
    }

    private fun checkDuplicate(name: String, ownId: Int) {
        for (reader in readers) {
            if (reader.id != ownId && reader.name.equals(name.trim(), ignoreCase = true)) {
                throw IllegalArgumentException("A reader with this name already exists.")
            }
        }
    }

    private fun nextId(): Int {
        var highest = 0
        for (reader in readers) {
            if (reader.id > highest) highest = reader.id
        }
        return highest + 1
    }

    private fun load() {
        val text = readTextFile(filePath)
        if (text.isBlank()) return
        try {
            readers.addAll(json.decodeFromString<List<Reader>>(text))
        } catch (e: Exception) {
            println("Could not read $filePath, starting with an empty list.")
        }
    }

    private fun save() {
        writeTextFile(filePath, json.encodeToString<List<Reader>>(readers))
    }
}