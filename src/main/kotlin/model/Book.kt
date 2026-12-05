package model

data class Book (

    val id: Int = 0,
        var title: String = "",
        var author: String,
        var genre: String,
        var year: Int,
        var pageCount: Int,
        var pagesRead: Int = 0,
        var status: String = "To read",
        var rating: Int? = null
    )

{
    override fun toString(): String {
        val progress = if (pageCount > 0) pagesRead * 100 / pageCount else 0
        val ratingText = rating?.let { "$it/5" } ?: "not rated"

        return "[$id] \"$title\" by $author ($year)\n" +
                "     Genre: $genre | Status: $status | " +
                "Progress: $pagesRead/$pageCount pages ($progress%) | Rating: $ratingText"
    }
}
