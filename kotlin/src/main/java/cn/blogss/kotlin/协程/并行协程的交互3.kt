package cn.blogss.kotlin.协程

import cn.blogss.kotlin.network.NetworkManager
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main(){
    // runBlocking 会等它内部的所有子协程结束之后再返回
    runBlocking {

        // 协程的流程上有依赖，但是不依赖结果，也可以使用 join
        val job1 = launch {
            NetworkManager.jokeService.getJoke()
            println("job1 end")
        }

        val job2 = launch {
            // 等待第一个协程执行结束
            job1.join()
            println("job2 start")
            NetworkManager.jokeService.getJoke()
        }

    }

    println("main end")
}
