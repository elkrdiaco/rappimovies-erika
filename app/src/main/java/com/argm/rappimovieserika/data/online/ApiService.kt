package com.argm.rappimovieserika.data.online

import com.argm.rappimovieserika.core.Constants
import com.argm.rappimovieserika.data.model.*
import com.argm.rappimovieserika.data.online.client.GeneroClient
import com.argm.rappimovieserika.data.online.client.MovieClient
import com.argm.rappimovieserika.data.online.client.VideoClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiService @Inject constructor(private val apiMovie : MovieClient, private val apiVideo: VideoClient, private val apiGeneros: GeneroClient){
    /**
     * Obtener las peliculas mas populares
     */
    suspend fun getMoviesUpcoming(): MoviesModel {
        return withContext(Dispatchers.IO){
            try{
                val response = apiMovie.getMoviesUpcoming()
                (response.body() ?: emptyList<MovieModel>()) as MoviesModel
            }catch (e:Exception){
                emptyList<MovieModel>() as MoviesModel
            }
        }
    }
    /**
     * Obtener las peliculas en tendencia
     */
    suspend fun getMoviesTopRated(): MoviesModel {
        return withContext(Dispatchers.IO){
            try{
                val response = apiMovie.getMoviesTopRated()
                (response.body() ?: emptyList<MovieModel>()) as MoviesModel
            }catch (e:Exception){
                emptyList<MovieModel>() as MoviesModel
            }
        }
    }

    /**
     * Obtener las peliculas en Recien Reproducidas
     */
    suspend fun getMoviesYear(): MoviesModel {
        return withContext(Dispatchers.IO){
            try{
                val response = apiMovie.getMoviesYear()
                (response.body() ?: emptyList<MovieModel>()) as MoviesModel
            }catch (e:Exception){
                emptyList<MovieModel>() as MoviesModel
            }
        }
    }

    /**
     * Obtener las peliculas en Populares
     */
    suspend fun getMoviesForLanguage(): MoviesModel {
        return withContext(Dispatchers.IO){
            try{
                val response = apiMovie.getMoviesLanguage()
                (response.body() ?: emptyList<MovieModel>()) as MoviesModel
            }catch (e:Exception){
                emptyList<MovieModel>() as MoviesModel
            }
        }
    }

    /**
     * Obtener las Generos
     */
    suspend fun getGenres(): GenerosModel {
        return withContext(Dispatchers.IO){
            try{
                val response = apiGeneros.getGenres()
                (response.body() ?: emptyList<GeneroModel>()) as GenerosModel
            }catch (e:Exception){
                emptyList<GeneroModel>() as GenerosModel
            }
        }
    }
    /**
     * Obtener los videos que pertenecen a un ID
     */
    suspend fun getVideosForID(idMovie: Int): VideosModel {
        return withContext(Dispatchers.IO){
            try{
                var url = Constants.URL_GET_VIDEO
                url = url.replace(Constants.KEY_REPLACE_GET_VIDEO, idMovie.toString())
                val response = apiVideo.getVideosForId(url)
                (response.body() ?: emptyList<VideoModel>()) as VideosModel
            }catch (e:Exception){
                emptyList<VideoModel>() as VideosModel
            }
        }
    }
}