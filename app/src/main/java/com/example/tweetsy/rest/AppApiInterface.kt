package com.example.tweetsy.rest

import com.example.tweetsy.models.TweetsResponse
import com.example.tweetsy.rest.WebConstants.ENDPOINT_GET_CATEGORIES
import com.example.tweetsy.rest.WebConstants.ENDPOINT_GET_TWEETS
import com.example.tweetsy.rest.WebConstants.KEY_MASTER
import com.example.tweetsy.rest.WebConstants.KEY_X_JSON_PATH
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header

interface AppApiInterface {
    @GET(ENDPOINT_GET_TWEETS)
    suspend fun getTweets(
        @Header("X-Master-Key") key: String = KEY_MASTER,
        @Header("X-JSON-Path") category: String
    ): Response<List<TweetsResponse>>


    @GET(ENDPOINT_GET_CATEGORIES)
    suspend fun getCategories(
        @Header("X-Master-Key") key: String = KEY_MASTER,
        @Header("X-JSON-Path") path: String = KEY_X_JSON_PATH
    ): Response<List<String>>
}

