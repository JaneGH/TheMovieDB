package com.itclimb.themoviedb.data.repository

import com.itclimb.themoviedb.data.remote.ApiService
import com.itclimb.themoviedb.data.remote.dto.MovieResult
import com.itclimb.themoviedb.domain.model.AppError
import com.itclimb.themoviedb.domain.model.AppResult
import com.itclimb.themoviedb.domain.repository.PopularRepository
import okio.IOException
import retrofit2.HttpException
import kotlin.coroutines.cancellation.CancellationException

class PopularRepositoryImpl (val apiService: ApiService): PopularRepository {
    override suspend fun uploadPopularFilms(): AppResult<List<MovieResult>> {

            return try {
                val result = apiService.getPopular(
                    page = "3"
                )
                 AppResult.Success(result.movieResults)
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                 AppResult.Error(AppError.Network)
            } catch (e: HttpException) {
                 AppResult.Error(AppError.Http(e.code()))

            } catch (e: Exception) {
                 AppResult.Error(AppError.Unknown)
            }


    }

}