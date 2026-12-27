package cn.blogss.kotlin.协程

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

/**
 *  */
fun main() {
    runBlocking {
        /**
         * 使用 launch 启动启动协程的时候，可以指定协程运行所在的线程
         */
        val job1 = launch(Dispatchers.IO) {
            delay(1000.milliseconds)
            println("job1 thread name: ${Thread.currentThread().name}")
        }

        val job2 = launch(Dispatchers.Default) {
            delay(1000.milliseconds)
            println("job2 thread name: ${Thread.currentThread().name}")
        }


        /**
         * 使用 withContext 挂起函数，可以在协程内部手动切换线程
         * 挂起函数会挂起当前当前的协程，并释放出当前的线程，挂起函数会继续运行
         */

        val job3 = launch {
            println("job3 start")
            println("job3 thread name: ${Thread.currentThread().name}")
            // 挂起函数会挂起当前的 job3 协程
            withContext(Dispatchers.IO) {
                println("withContext thread name: ${Thread.currentThread().name}")
                delay(2000.milliseconds)
            }
            // 挂起函数执行完毕，会自动切回来
            println("job3 thread name: ${Thread.currentThread().name}")
        }
    }
}
