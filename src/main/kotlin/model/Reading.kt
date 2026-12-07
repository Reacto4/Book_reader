package model

import kotlinx.serialization.Serializable

@Serializable

data class Reading(
    val id: Int,
    val readerId: Int,
    val bookId: Int,
    var status: String,
    var pagesRead: Int,
    var rating: Int,
    var totalMinutes: Int
) {
    override fun toString(): String {
        val ratingText = if (rating == 0) "not rated" else "$rating/5"
        return "Status: $status | Pages read: $pagesRead | Rating: $ratingText | " +
                "Time read: $totalMinutes min"
    }
}