package cn.blogss.kotlin.协程

import cn.blogss.kotlin.network.NetworkManager
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main(){
    // runBlocking 会等它内部的所有子协程结束之后再返回
    runBlocking {
        // 1. 并行启动2个协程
        launch {
            val res1 = NetworkManager.jokeService.getJoke()
            println("笑话1: $res1")
        }
        launch {
            val res2 = NetworkManager.jokeService.getJoke()
            println("笑话2: $res2")
        }

        // 2. 启动一个协程，串行执行网络请求，会更慢
        launch {
            val res3 = NetworkManager.jokeService.getJoke()
            println("笑话3: $res3")
            val res4 = NetworkManager.jokeService.getJoke()
            println("笑话4: $res4")
        }
    }

    println("main end")
}
