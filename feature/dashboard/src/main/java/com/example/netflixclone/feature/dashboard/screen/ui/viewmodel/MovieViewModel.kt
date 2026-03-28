package com.example.netflixclone.feature.dashboard.screen.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.utils.NetworkResult
import com.example.netflixclone.feature.dashboard.data.usecase.MovieUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MovieViewModel @Inject constructor(private val movieUseCase: MovieUseCase) : ViewModel() {
    private val _movieState = MutableStateFlow(MovieState())
    val movieState : StateFlow<MovieState> get() = _movieState

    init {
        getTrendingMovie()
    }

    private fun getTrendingMovie() {
        viewModelScope.launch {
            when(val response = movieUseCase.invoke()) {
                is NetworkResult.Error -> _movieState.emit(
                    MovieState(
                        error = response.message?:"Something went wrong"
                    )
                )
                is NetworkResult.Loading -> _movieState.emit(MovieState(isLoading = true))
                is NetworkResult.Success -> _movieState.emit(MovieState(movie = response.data))
            }
        }
    }
}