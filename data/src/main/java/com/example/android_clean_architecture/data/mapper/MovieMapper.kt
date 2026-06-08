package com.example.android_clean_architecture.data.mapper

import com.example.android_clean_architecture.data.model.MovieDto
import com.example.android_clean_architecture.domain.model.Movie

/**
 * Mapper: Converts Data DTOs to Domain Entities.
 * This prevents implementation details of the API from leaking into the business logic.
 */
fun MovieDto.toDomainMovie(): Movie {
    return Movie(
        id = id,
        name = name,
        summary = summary ?: "",
        imageUrl = image?.medium,
        rating = rating?.average,
        genres = genres ?: emptyList()
    )
}
