package com.itclimb.themoviedb.domain.repository

import com.itclimb.themoviedb.data.remote.dto.MovieResult
import com.itclimb.themoviedb.domain.model.AppResult

interface PopularRepository {
    suspend fun uploadPopularFilms() : AppResult<List<MovieResult>>
}