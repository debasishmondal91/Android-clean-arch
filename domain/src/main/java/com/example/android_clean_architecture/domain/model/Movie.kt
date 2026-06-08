package com.example.android_clean_architecture.domain.model

/**
 * Domain Entity: This is the core business model.
 * It is completely independent of any framework or API response format.
 */
data class Movie(
    val id: Int,
    val name: String,
    val summary: String,
    val imageUrl: String?,
    val rating: Double?,
    val genres: List<String>
)
