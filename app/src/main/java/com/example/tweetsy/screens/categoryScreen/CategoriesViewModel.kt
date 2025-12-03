package com.example.tweetsy.screens.categoryScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tweetsy.rest.MainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoriesViewModel @Inject constructor(
    private val repository: MainRepository
) : ViewModel() {
    val categories = repository.categories

    init {
        viewModelScope.launch {
            repository.getCategories()
        }
    }
}