package com.itclimb.themoviedb.domain.model

sealed interface AppError {
    data object Network: AppError
    data class Http(
        val code:Int
    ): AppError
    data object Unknown: AppError
}