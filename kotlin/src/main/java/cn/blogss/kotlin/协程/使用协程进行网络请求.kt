package cn.blogss.kotlin.协程

import cn.blogss.kotlin.network.NetworkManager
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {

    try {
        val resp = NetworkManager.jokeService.getJoke()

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
    println("main end")
}
