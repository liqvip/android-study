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
                delay(3000.milliseconds)
                println("child job done")
            }

            delay(1000.milliseconds)
            // 抛出 CancellationException 异常，会取消父协程
            // 父协程取消了，子协程会跟着取消
            // 异常流程不同于取消流程，异常流程除了会取消协程自身，还会继续往上取消它的父协程
            throw CancellationException("User invalid!")
        }

        // 延时 500 ms 再打印，保证 childJob 协程已启动
        delay(500.milliseconds)
        println("isActive: parent - ${parentJob.isActive}, child - ${childJob?.isActive}")
        println("isCancelled: parent - ${parentJob.isCancelled}, child - ${childJob?.isCancelled}")
        delay(1000.milliseconds)
        println("isActive: parent - ${parentJob.isActive}, child - ${childJob?.isActive}")
        println("isCancelled: parent - ${parentJob.isCancelled}, child - ${childJob?.isCancelled}")
    }
}
