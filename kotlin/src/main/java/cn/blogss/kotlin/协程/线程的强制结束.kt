package cn.blogss.kotlin.协程

import kotlinx.coroutines.runBlocking
import kotlin.concurrent.thread

fun main() = runBlocking<Unit> {
    val thread = thread {
        println("Thread: I'm running!")
        Thread.sleep(500)
        println("Thread: I'm done")
    }

    Thread.sleep(100)
    thread.stop()
}
