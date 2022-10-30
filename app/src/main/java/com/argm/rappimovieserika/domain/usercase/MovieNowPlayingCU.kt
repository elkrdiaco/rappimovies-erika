package com.argm.rappimovieserika.domain.usercase
import com.argm.rappimovieserika.core.Constants
import com.argm.rappimovieserika.data.offline.entity.toDataBase
import com.argm.rappimovieserika.data.repository.MovieRepository
import com.argm.rappimovieserika.domain.model.Movie
import javax.inject.Inject

class MovieNowPlayingCU @Inject constructor(private val repository : MovieRepository) {
    suspend operator fun invoke(): List<Movie> {
        val movies = repository.getMoviesFromApi(Constants.TYPE_MOVIES_NOW_PLAYING)
        return if (movies.isNotEmpty()){
            repository.removeMoviesDB(movies.map { it.toDataBase(Constants.TYPE_MOVIES_NOW_PLAYING) })
            repository.insertMoviesDB(movies.map { it.toDataBase(Constants.TYPE_MOVIES_NOW_PLAYING) })
            movies
        }else{
            repository.getMoviesFromDB(Constants.TYPE_MOVIES_NOW_PLAYING)
        }
    }
}
