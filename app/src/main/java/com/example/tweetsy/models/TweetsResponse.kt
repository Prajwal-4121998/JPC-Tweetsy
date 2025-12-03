package com.example.tweetsy.models

import androidx.annotation.Keep
import com.google.gson.annotations.SerializedName

@Keep
data class TweetsResponse(
    @SerializedName("category") val category: String? = null,
    @SerializedName("tweet") val tweet: String? = null,
)