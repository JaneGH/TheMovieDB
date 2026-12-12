package com.itclimb.themoviedb.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.itclimb.themoviedb.domain.repository.PopularRepository

class PopularMoviesViewModelFactory (val repository: PopularRepository) : ViewModelProvider.Factory {
    public override fun <T : ViewModel> create(modelClass: Class<T>): T =
        PopularMoviesViewModel(
            repository
        ) as T
}