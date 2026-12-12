package com.itclimb.themoviedb.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itclimb.themoviedb.domain.model.AppError
import com.itclimb.themoviedb.domain.model.AppResult
import com.itclimb.themoviedb.domain.repository.PopularRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PopularMoviesViewModel(
    private val popularMovieRepository: PopularRepository
) : ViewModel() {

    private val _state =
        MutableStateFlow<PopularMovieState>(PopularMovieState.Idle)

    val state = _state.asStateFlow()

    fun getPopularMovie() {
        viewModelScope.launch {

            _state.value = PopularMovieState.Loading

            _state.value = when (
                val result = popularMovieRepository.uploadPopularFilms()
            ) {
                is AppResult.Success ->
                    PopularMovieState.Success(result.data)

                is AppResult.Error ->
                    PopularMovieState.Error(
                        getErrorMessage(result.error)
                    )
            }
        }
    }

    private fun getErrorMessage(error: AppError): String =
        when (error) {
            is AppError.Http -> "Http error ${error.code}"
            AppError.Network -> "Network error"
            AppError.Unknown -> "Unknown error"
        }
}