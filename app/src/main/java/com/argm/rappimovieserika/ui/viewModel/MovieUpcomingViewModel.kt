package com.argm.rappimovieserika.ui.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.argm.rappimovieserika.domain.model.Movie
import com.argm.rappimovieserika.domain.usercase.MovieUpcomingCU
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class MovieUpcomingViewModel @Inject constructor(
    private val movieCU : MovieUpcomingCU
) : ViewModel() {
    //LiveData
    val moviesModel = MutableLiveData<List<Movie>>()
    val isLoading =  MutableLiveData<Boolean>()

    fun onCreate() {
        viewModelScope.launch {
            isLoading.postValue(true)
            val result = movieCU()
            if (!result.isNullOrEmpty()) {
                moviesModel.postValue(result)
            }
            isLoading.postValue(false)
        }
    }
}