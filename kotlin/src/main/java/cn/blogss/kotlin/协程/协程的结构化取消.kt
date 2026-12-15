package cn.blogss.kotlin.协程

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.measureTime

fun main(){
    runBlocking {
        val job = launch {
            val childJob = launch {
                println("child job started")
                delay(3000.milliseconds)
                println("child job finished")
            }
        }

        delay(1000.milliseconds)
        // 取消父协程，子协程会跟着取消
        job.cancel()
        // 打印一下父协程等待的时长
        measureTime { job.join() }.also { println("Duration: $it") }

    }
}
