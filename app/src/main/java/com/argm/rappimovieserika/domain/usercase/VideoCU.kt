package com.argm.rappimovieserika.domain.usercase;

import com.argm.rappimovieserika.data.offline.entity.toDataBase
import com.argm.rappimovieserika.data.repository.VideoRepository
import com.argm.rappimovieserika.domain.model.Video
import retrofit2.http.Url
import javax.inject.Inject

class VideoCU @Inject constructor(private val repository : VideoRepository) {
    suspend operator fun invoke(idMovie: Int): List<Video> {
        val videos = repository.getVideosForIdApi(idMovie)
        return if (videos.isNotEmpty()){
            repository.removeVideosDB(idMovie)
            repository.insertVideosDB(videos.map { it.toDataBase(idMovie) })
            videos
        }else{
            repository.getVideosForIdDB(idMovie)
        }
    }
}
