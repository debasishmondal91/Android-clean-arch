package com.example.android_clean_architecture.domain.usecase

import com.example.android_clean_architecture.domain.model.Movie
import com.example.android_clean_architecture.domain.repository.MovieRepository
import javax.inject.Inject

/**
 * Use Case: Contains specific business logic for fetching movies.
 * It coordinates the flow of data from the repository to the UI.
 */
class GetMoviesUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(): Result<List<Movie>> {
        return try {
            Result.success(repository.getMovies())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
