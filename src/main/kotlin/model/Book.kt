package model

import kotlinx.serialization.Serializable

@Serializable

data class Book(

    val id: Int,
    var title: String,
    var author: String,
    var genre: String,
    var year: Int,
    var pageCount: Int
    )

{
    override fun toString(): String {
        return "[$id] \"$title\" by $author ($year) | $genre | $pageCount pages"
    }
}
