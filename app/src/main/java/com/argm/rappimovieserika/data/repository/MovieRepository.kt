package com.argm.rappimovieserika.data.repository

import com.argm.rappimovieserika.core.Constants
import com.argm.rappimovieserika.data.offline.dao.MovieDao
import com.argm.rappimovieserika.data.offline.entity.MovieEntity
import com.argm.rappimovieserika.data.online.ApiService
import com.argm.rappimovieserika.domain.model.Movie
import com.argm.rappimovieserika.domain.model.toDomain
import javax.inject.Inject

class MovieRepository  @Inject constructor(
    private val api : ApiService,
    private val dao : MovieDao
){
    suspend fun getMoviesFromApi(type_movies: Int?): List<Movie> {
        if (type_movies== Constants.TYPE_MOVIES_UPCOMING){
            return try {
                (api.getMoviesUpcoming()).results.map { it.toDomain(type_movies) }
            }catch (e: Exception){
                emptyList()
            }

        }else if (type_movies==Constants.TYPE_MOVIES_TOP_RATED){
            return try {
                (api.getMoviesTopRated()).results.map { it.toDomain(type_movies) }
            }catch (e: Exception){
                emptyList()
            }
        }else if (type_movies==Constants.TYPE_MOVIES_LANGUAGE){
            return try {
                (api.getMoviesForLanguage()).results.map { it.toDomain(type_movies) }
            }catch (e: Exception){
                emptyList()
            }
        }else if (type_movies==Constants.TYPE_MOVIES_YEAR){
            return try {
                (api.getMoviesYear()).results.map { it.toDomain(type_movies) }
            }catch (e: Exception){
                emptyList()
            }
        }else{
            return try {
                (api.getMoviesUpcoming()).results.map { it.toDomain(type_movies!!) }
            }catch (e: Exception){
                emptyList()
            }
        }
    }

    suspend fun getMoviesFromDB(type_movies: Int?): List<Movie> {
        return try {
            (dao.getAllMoviesDB(type_movies!!)).map { it.toDomain(type_movies!!) }
        }catch (e: Exception){
            emptyList()
        }
    }

    suspend fun insertMoviesDB(movies: List<MovieEntity>){
        dao.insertMoviesOnlyTypeDB(movies)
    }

    /*suspend fun removeMoviesDB(movies: List<MovieEntity>){
        dao.deleteMoviesOnlyTypeDB(movies)
    }*/
    suspend fun removeMoviesForTypeDB(type: Int){
        dao.deleteForTypeDB(type)
    }
}