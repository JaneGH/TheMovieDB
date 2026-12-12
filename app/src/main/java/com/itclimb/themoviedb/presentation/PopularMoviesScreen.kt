package com.itclimb.themoviedb.presentation

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.itclimb.themoviedb.data.remote.ApiClient
import com.itclimb.themoviedb.data.repository.PopularRepositoryImpl

@Composable
fun PopularMoviesScreen(modifier: Modifier,
                        viewModel: PopularMoviesViewModel = viewModel(
                   factory = PopularMoviesViewModelFactory(
                       repository = PopularRepositoryImpl(ApiClient.apiService)
                   )
               )
                        ) {
  val apiService = ApiClient.apiService
    val state by viewModel.state.collectAsStateWithLifecycle(Lifecycle.State.STARTED)
    LaunchedEffect(Unit) {
        viewModel.getPopularMovie()
    }

    when (state) {
        is PopularMovieState.Error -> Text((state as PopularMovieState.Error).message)
        PopularMovieState.Idle -> Text("Wait for result")
        PopularMovieState.Loading -> Text("Loading...")
        is PopularMovieState.Success -> {
            val result = (state as PopularMovieState.Success).result
            LazyColumn{
                items(result){ filmResult ->
                    Text(filmResult.title)
                }
            }
        }
    }
}