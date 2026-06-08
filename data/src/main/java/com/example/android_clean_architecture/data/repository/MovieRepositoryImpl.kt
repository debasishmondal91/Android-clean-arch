package com.example.android_clean_architecture.data.repository

import com.example.android_clean_architecture.data.api.MovieApiService
import com.example.android_clean_architecture.data.mapper.toDomainMovie
import com.example.android_clean_architecture.domain.model.Movie
import com.example.android_clean_architecture.domain.repository.MovieRepository
import javax.inject.Inject

/**
 * Repository Implementation: Implements the interface defined in the domain layer.
 * It uses the API service to fetch data and maps it to domain objects.
 */
class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService
) : MovieRepository {
    override suspend fun getMovies(): List<Movie> {
        return apiService.getMovies().map { it.toDomainMovie() }
    }

    override suspend fun searchMovies(query: String): List<Movie> {
        return apiService.searchMovies(query).map { it.show.toDomainMovie() }
    }
}
