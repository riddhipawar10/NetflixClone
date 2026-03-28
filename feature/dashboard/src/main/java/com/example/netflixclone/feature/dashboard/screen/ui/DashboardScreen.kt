package com.example.netflixclone.feature.dashboard.screen.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import coil.compose.AsyncImage
import com.example.netflixclone.feature.dashboard.domain.domainModel.movie.Result
import com.example.netflixclone.feature.dashboard.screen.ui.viewmodel.MovieViewModel

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    viewModel: MovieViewModel = hiltViewModel()
){
    val state = viewModel.movieState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        when{
            state.value.isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            state.value.movie?.results?.isNotEmpty() == true -> {
                TrendingMovieList(
                    movie = state.value.movie?.results
                )
            }
            state.value.error.isNotEmpty() -> {

            }
        }
    }
}


@Composable
fun TrendingMovieList(movie: List<Result?>?){
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(movie?.size ?: 0) {
            MovieCard(movie = movie?.get(it))
        }
    }
}

@Composable
fun MovieCard(movie: Result?) {
    Card(modifier = Modifier.padding(10.dp),
        elevation = CardDefaults.elevatedCardElevation(draggedElevation = 5.dp)
    ) {
        AsyncImage(
            modifier = Modifier.fillMaxWidth(),
            model = "https://image.tmdb.org/t/p/w500" + movie?.posterPath,
            contentDescription = "Movie Poster"
        )
        Text(text = movie?.title ?: "")
        Text(text = movie?.overview ?: "")
        Text(text = movie?.releaseDate ?: "")
        Text(text = movie?.voteAverage.toString())
    }
}
