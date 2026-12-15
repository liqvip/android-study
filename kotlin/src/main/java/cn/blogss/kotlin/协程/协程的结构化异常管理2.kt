package cn.blogss.kotlin.协程

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds


fun main(){
    runBlocking {
        var childJob: Job? = null
        val parentJob = launch {
            println("parent job start")
            childJob = launch {
                println("child job start")
                delay(1000.milliseconds)
                // 异常流程不同于取消流程，异常流程除了会取消协程自身，还会继续往上取消它的父协程
                throw IllegalStateException("User invalid!")
            }

        }
    }
}
