package com.example.netflixclone.feature.dashboard.screen.ui.viewmodel

import com.example.netflixclone.feature.dashboard.domain.domainModel.movie.Movie

data class MovieState(
    val isLoading : Boolean = false,
    val movie: Movie? = null,
    val error : String = ""
)
