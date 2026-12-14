package cn.blogss.kotlin.协程

import cn.blogss.kotlin.network.NetworkManager
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main(){
    // runBlocking 会等它内部的所有子协程结束之后再返回
    runBlocking {
        // 2个协程都用 async 启动

        val deferred1 = async {
            NetworkManager.jokeService.getJoke()
        }

        val deferred2 = async {
            NetworkManager.jokeService.getJoke()
        }

        val res1 = deferred1.await()
        val res2 = deferred2.await()
        println("笑话1：$res1")
        println("笑话2: $res2")
    }

    println("main end")
}
