package com.argm.rappimovieserika.ui.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.argm.rappimovieserika.domain.model.Movie
import com.argm.rappimovieserika.domain.usercase.MoviePopularCU
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class MovieLanguageViewModel @Inject constructor(
    private val movieCU : MoviePopularCU
) : ViewModel() {
    //LiveData
    val movies = MutableLiveData<List<Movie>>()
    val isLoading =  MutableLiveData<Boolean>()

    fun onCreate() {
        viewModelScope.launch {
            isLoading.postValue(true)
            val result = movieCU()
            if (!result.isNullOrEmpty()) {
                movies.postValue(result.subList(0,6))
            }
            isLoading.postValue(false)
        }
    }
}