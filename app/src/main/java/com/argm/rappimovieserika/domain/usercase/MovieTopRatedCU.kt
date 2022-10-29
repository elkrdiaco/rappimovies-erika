package com.argm.rappimovieserika.domain.usercase
import com.argm.rappimovieserika.core.Constants
import com.argm.rappimovieserika.data.offline.entity.toDataBase
import com.argm.rappimovieserika.data.repository.MovieRepository
import com.argm.rappimovieserika.domain.model.Movie
import javax.inject.Inject

class MovieTopRatedCU @Inject constructor(private val repository : MovieRepository) {
    suspend operator fun invoke(): List<Movie> {
        //0 popular //2 topRate
        val movies = repository.getMoviesFromApi(Constants.TYPE_MOVIES_TOP_RATED)
        return if (movies.isNotEmpty()){
            repository.removeMoviesDB(movies.map { it.toDataBase(Constants.TYPE_MOVIES_TOP_RATED) })
            repository.insertMoviesDB(movies.map { it.toDataBase(Constants.TYPE_MOVIES_TOP_RATED) })
            movies
        }else{
            //0 popular //2 topRate
            repository.getMoviesFromDB(Constants.TYPE_MOVIES_TOP_RATED)
        }
    }
}
