package com.itclimb.themoviedb.domain.model

import android.os.Message

sealed interface AppResult<out T> {
    data class Success<R>(val data: R) : AppResult<R>
    data class Error(
        val error: AppError
    ) : AppResult<Nothing>
}