package com.example.remote.api

import com.example.remote.model.response.movie.MovieResponse
import retrofit2.http.GET

interface MovieApi {

    @GET("trending/all//day")
    suspend fun getTrendingMovies() : MovieResponse
}