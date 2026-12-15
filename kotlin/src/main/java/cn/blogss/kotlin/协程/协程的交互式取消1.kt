package cn.blogss.kotlin.协程

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main(){
    runBlocking {
        val job = launch(Dispatchers.Default) { // 为了测试，在后台线程运行
            var count = 0

            while(true) {
                println("count: ${count++}")
                // 本质上是 delay 函数抛出了异常，正常的交互式取消，需要判断 isActive
                delay(500.milliseconds)
            }
        }

        // 等待 3s，然后取消协程
        delay(3000.milliseconds)
        job.cancel()
    }
}