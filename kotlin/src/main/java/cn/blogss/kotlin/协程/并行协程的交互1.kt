package cn.blogss.kotlin.协程

import cn.blogss.kotlin.network.NetworkManager
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main(){
    // runBlocking 会等它内部的所有子协程结束之后再返回
    runBlocking {
        // 一个协程使用 async 启动
        val deferred = async {
            NetworkManager.jokeService.getJoke()
        }
        launch {
            val res2 = NetworkManager.jokeService.getJoke()
            // 调用 await 等待 async 返回的结果
            val res1 = deferred.await()
            println("笑话1：$res1")
            println("笑话2: $res2")
        }
    }

    println("main end")
}
