package cn.blogss.kotlin.协程

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.isActive
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main(){
    runBlocking {
        val job = launch(Dispatchers.Default) { // 为了测试，在后台线程运行
            var count = 0
            while (true) {
                // 在耗时操作之前检查线程是否被中断
                // 结束线程是直接 return，但结束协程是抛出 CancellationException 这个特殊的异常
                // 等价调用 ensureActive() 函数
                if(!coroutineContext.job.isActive) throw CancellationException()

                count++
                if(count % 100_000_000 == 0) {
                    println(count)
                }
                if(count % 1_000_000_000 == 0) {
                    println(count)
                    break
                }
            }
        }

        // 等待 2s，然后取消协程
        delay(2000.milliseconds)
        // cancel 方法和线程的 interrupt 类似，都是设置一个标志
        job.cancel()
    }
}