package com.argm.rappimovieserika.data.online

import com.argm.rappimovieserika.data.model.MovieModel
import com.argm.rappimovieserika.data.model.MoviesModel
import com.argm.rappimovieserika.data.online.client.MovieClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.lang.Exception
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiService @Inject constructor(private val apiMovie : MovieClient){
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
}