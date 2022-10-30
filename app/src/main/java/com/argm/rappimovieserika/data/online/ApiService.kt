package com.argm.rappimovieserika.data.online

import com.argm.rappimovieserika.core.Constants
import com.argm.rappimovieserika.data.model.MovieModel
import com.argm.rappimovieserika.data.model.MoviesModel
import com.argm.rappimovieserika.data.model.VideoModel
import com.argm.rappimovieserika.data.model.VideosModel
import com.argm.rappimovieserika.data.online.client.MovieClient
import com.argm.rappimovieserika.data.online.client.VideoClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.http.Url
import java.lang.Exception
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiService @Inject constructor(private val apiMovie : MovieClient, private val apiVideo: VideoClient){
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
    suspend fun getMoviesNowPlaying(): MoviesModel {
        return withContext(Dispatchers.IO){
            try{
                val response = apiMovie.getMoviesNowPlaying()
                (response.body() ?: emptyList<MovieModel>()) as MoviesModel
            }catch (e:Exception){
                emptyList<MovieModel>() as MoviesModel
            }
        }
    }

    /**
     * Obtener las peliculas en Populares
     */
    suspend fun getMoviesPopular(): MoviesModel {
        return withContext(Dispatchers.IO){
            try{
                val response = apiMovie.getMoviesPopular()
                (response.body() ?: emptyList<MovieModel>()) as MoviesModel
            }catch (e:Exception){
                emptyList<MovieModel>() as MoviesModel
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