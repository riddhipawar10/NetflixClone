package com.example.netflixclone.feature.dashboard.data.mapper

import com.example.netflixclone.feature.dashboard.domain.domainModel.movie.Movie
import com.example.netflixclone.feature.dashboard.domain.domainModel.movie.Result
import com.example.remote.model.response.movie.MovieResponse
import com.example.remote.model.response.movie.ResultResponse

fun MovieResponse.toDomain() : Movie {
    return Movie(
        results = results?.map { it?.toDomain() }
    )
}

fun ResultResponse.toDomain() : Result {
    return Result(
        adult,
        backdropPath,
        firstAirDate,
        genreIds,
        id,
        mediaType,
        name,
        originCountry,
        originalLanguage,
        originalName,
        originalTitle,
        overview,
        popularity,
        posterPath,
        releaseDate,
        title,
        video,
        voteAverage,
        voteCount
    )
}