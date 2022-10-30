package com.argm.rappimovieserika.data.online.client

import com.argm.rappimovieserika.core.Constants
import com.argm.rappimovieserika.data.model.MoviesModel
import retrofit2.Response
import retrofit2.http.*

interface MovieClient {
    @GET(Constants.URL_MOVIES_UPCOMING)
    suspend fun getMoviesUpcoming(): Response<MoviesModel>
    @GET(Constants.URL_MOVIES_TOP_RATED)
    suspend fun getMoviesTopRated(): Response<MoviesModel>
    @GET(Constants.URL_MOVIES_NOW_PLAYING)
    suspend fun getMoviesNowPlaying(): Response<MoviesModel>
    @GET(Constants.URL_MOVIES_POPULAR)
    suspend fun getMoviesPopular(): Response<MoviesModel>
}