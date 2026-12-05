package model

data class Reader(
    val id: Int,
    var name: String
) {
    override fun toString(): String {
        return "[$id] $name"
    }
}