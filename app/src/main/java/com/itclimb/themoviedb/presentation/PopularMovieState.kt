package com.itclimb.themoviedb.presentation

import com.itclimb.themoviedb.data.remote.dto.MovieResult

sealed interface PopularMovieState {
    object Loading : PopularMovieState
    object  Idle : PopularMovieState
    data class Success(
        val result: List<MovieResult>
    ): PopularMovieState
    data class Error(val message: String) : PopularMovieState
}