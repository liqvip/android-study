package cn.blogss.kotlin.协程

import kotlinx.coroutines.runBlocking
import kotlin.concurrent.thread

/**
 * 使用 interrupt 让线程自己结束，只是设置一个标志，通知线程
 */
fun main() = runBlocking<Unit> {
    val thread = thread {
        println("Thread: I'm running!")
//        Thread.sleep(500)
        var count = 0
        while (true) {
            // 在耗时操作之前检查线程是否被中断
            if(Thread.currentThread().isInterrupted) return@thread

            count++
            if(count % 100_000_000 == 0) {
                println(count)
            }
            if(count % 1_000_000_000 == 0) {
                println(count)
                break
            }
        }
        println("Thread: I'm done")
    }

    Thread.sleep(500)
    thread.interrupt()
}
