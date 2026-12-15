package cn.blogss.kotlin.协程

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.EmptyCoroutineContext


/**
 * 可以把 Job 或者 Coroutine 看成一个协程
 */
fun main() {
    runBlocking {
        val scope = CoroutineScope(EmptyCoroutineContext)

        // 启动一个协程
        var innerScope: CoroutineScope? = null
        val job = scope.launch {
            innerScope = this
            val dispatch = coroutineContext[ContinuationInterceptor]
            // 打印线程调度器
            println("dispatch: $dispatch")
        }
        // job 负责协程的开始/取消/状态判断等
        println("job: $job")
        println("innerScope: $innerScope")
        // 返回的 job 对象和 innerScope 是同一个
        println("job === innerScope: ${innerScope === job}")
    }
}