package cn.blogss.kotlin.协程

import cn.blogss.kotlin.network.ApiConfig
import cn.blogss.kotlin.network.service.JokeService
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

fun main() = runBlocking {
    val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    val retrofit = Retrofit.Builder()
        .baseUrl(ApiConfig.baseUrl)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val jokeService = retrofit.create(JokeService::class.java)

    try {
        // suspend 方法：runBlocking 会一直挂着等响应，不会提前结束进程
        val resp = jokeService.getJoke()

        if (resp.error) {
            println("接口返回错误：code=${resp.code}, message=${resp.message}")
            return@runBlocking
        }

        println("拿到 ${resp.jokes?.size ?: 0} 条笑话：")
        resp.jokes.orEmpty().forEachIndexed { index, joke ->
            println("${index + 1}. [${joke.category}] ${joke.text}")
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}
