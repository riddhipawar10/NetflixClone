package com.example.netflixclone.feature.dashboard.domain.repository

import com.example.common.utils.NetworkResult
import com.example.netflixclone.feature.dashboard.domain.domainModel.movie.Movie


interface MovieRepository {
    suspend fun getTrendingMovie() : NetworkResult<Movie>
}