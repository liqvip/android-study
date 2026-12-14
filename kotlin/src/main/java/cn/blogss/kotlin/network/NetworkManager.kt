package cn.blogss.kotlin.network

import cn.blogss.kotlin.network.service.JokeService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object NetworkManager {
    val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }
    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(ApiConfig.baseUrl)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val jokeService = retrofit.create(JokeService::class.java)
}