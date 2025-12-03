package com.example.tweetsy.rest

import com.example.tweetsy.models.TweetsResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

class MainRepository @Inject constructor(
    private val appApiInterface: AppApiInterface
) {

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories = _categories.asStateFlow()

    private val _tweets = MutableStateFlow<List<TweetsResponse>>(emptyList())
    val tweets = _tweets.asStateFlow()

    suspend fun getCategories() {
        val response = appApiInterface.getCategories()
        if (response.isSuccessful && response.body() != null) {
            _categories.emit(response.body()!!)
        }
    }

    suspend fun getTweets(category: String) {
        val response = appApiInterface.getTweets(category = "tweets[?(@.category==\"$category\")]")
        if (response.isSuccessful && response.body() != null) {
            _tweets.emit(response.body()!!)
        }
    }
}