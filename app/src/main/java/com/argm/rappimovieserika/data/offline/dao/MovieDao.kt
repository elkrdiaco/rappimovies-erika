package com.argm.rappimovieserika.data.offline.dao

import androidx.room.*
import com.argm.rappimovieserika.data.offline.entity.MovieEntity

@Dao
interface MovieDao {

    @Query("SELECT * FROM movie_table")
    suspend fun getAllMoviesDB(): List<MovieEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertMoviesOnlyTypeDB(movies: List<MovieEntity>)

    @Delete
    suspend fun deleteMoviesOnlyTypeDB(movies: List<MovieEntity>)
}