package com.argm.rappimovieserika.ui.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.argm.rappimovieserika.domain.model.Video
import com.argm.rappimovieserika.domain.usercase.VideoCU
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class VideoViewModel @Inject constructor(
    private val videoUseCase : VideoCU
) : ViewModel() {
    //LiveData
    val videos = MutableLiveData<List<Video>>()
    val isLoading =  MutableLiveData<Boolean>()

    fun onCreate(idMovie: Int) {
        viewModelScope.launch {
            isLoading.postValue(true)
            val result = videoUseCase(idMovie)
            if (!result.isNullOrEmpty()) {
                videos.postValue(result)
            }
            isLoading.postValue(false)
        }
    }
}