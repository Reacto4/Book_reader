package service

import model.Reader

class ReaderService {
    private val readers = mutableListOf<Reader>()

    fun addReader(name: String): Reader {
        validate(name)
        checkDuplicate(name, 0)
        val reader = Reader(nextId(), name.trim())
        readers.add(reader)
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
        return reader
    }

    fun deleteReader(id: Int) {
        val reader = getById(id)
        readers.remove(reader)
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
}