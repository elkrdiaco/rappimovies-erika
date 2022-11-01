package com.argm.rappimovieserika.ui.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.argm.rappimovieserika.domain.model.Genero
import com.argm.rappimovieserika.domain.usercase.GeneroCU
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GeneroViewModel @Inject constructor(
    private val cu : GeneroCU
) : ViewModel() {
    //LiveData
    val items = MutableLiveData<List<Genero>>()
    fun onCreate() {
        viewModelScope.launch {
            val result = cu()
            if (!result.isNullOrEmpty()) {
                items.postValue(result)
            }
        }
    }
}