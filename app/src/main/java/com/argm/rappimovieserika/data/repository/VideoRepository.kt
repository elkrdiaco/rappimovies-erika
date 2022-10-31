package com.argm.rappimovieserika.data.repository

import com.argm.rappimovieserika.data.offline.dao.VideoDao
import com.argm.rappimovieserika.data.offline.entity.VideoEntity
import com.argm.rappimovieserika.data.online.ApiService
import com.argm.rappimovieserika.domain.model.Video
import com.argm.rappimovieserika.domain.model.toDomain
import retrofit2.http.Url
import javax.inject.Inject

class VideoRepository  @Inject constructor(
    private val api : ApiService,
    private val dao : VideoDao
    ){
    suspend fun getVideosForIdApi(idMovie: Int): List<Video> {
        return try {
            (api.getVideosForID(idMovie)).results.map { it.toDomain(idMovie) }
        }catch (e: Exception){
            emptyList()
        }
    }

    suspend fun getVideosForIdDB(idMovie: Int): List<Video> {
        return try {
            (dao.getAllVideosDB(idMovie)).map { it.toDomain(idMovie) }
        }catch (e: Exception){
            emptyList()
        }
    }

    suspend fun insertVideosDB(videos: List<VideoEntity>){
        dao.insertVideosOnlyTypeDB(videos)
    }

    suspend fun removeVideosDB(idMovie: Int){
        dao.deleteVideosMovieDB(idMovie)
    }
}