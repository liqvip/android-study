package cn.blogss.kotlin.协程

import cn.blogss.kotlin.network.NetworkManager
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.ContinuationInterceptor


fun main(){
    // runBlocking 会等它内部的所有子协程结束之后再返回
    runBlocking {

        // 协程的流程上有依赖，但是不依赖结果，也可以使用 join
        val job1 = launch {
            println("job1 start")
            println("${coroutineContext[ContinuationInterceptor]}")
            NetworkManager.jokeService.getJoke()
            println("job1 end")
        }

        val job2 = launch {
            // 等待第一个协程执行结束
            println("job2 start")
            job1.join()
            NetworkManager.jokeService.getJoke()
            println("job2 end")
        }

    }

    println("main end")
}
