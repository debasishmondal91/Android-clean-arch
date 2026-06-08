package com.example.android_clean_architecture.data.model

import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object (DTO): Represents the raw API response structure.
 * This class should only exist in the :data module.
 */
data class MovieDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("summary") val summary: String?,
    @SerializedName("image") val image: ImageDto?,
    @SerializedName("rating") val rating: RatingDto?,
    @SerializedName("genres") val genres: List<String>?
)

data class ImageDto(
    @SerializedName("medium") val medium: String?,
    @SerializedName("original") val original: String?
)

data class RatingDto(
    @SerializedName("average") val average: Double?
)

data class MovieSearchResponse(
    @SerializedName("show") val show: MovieDto
)
