package cn.blogss.kotlin.协程

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.time.Duration.Companion.milliseconds

/**
 * 父子协程的关系：讨论父子协程的时候，应该把 Job 看作一个协程，因为父子协程是 Job 来管理的
 * 父子协程的结构化结束
 */
fun main() = runBlocking<Unit> {
    val scope = CoroutineScope(EmptyCoroutineContext)

    var innerJob: Job? = null
    val job = scope.launch {
        launch {
            innerJob = coroutineContext[Job]
            delay(100.milliseconds)
        }
    }


    // 打印一下 join 的耗时，证明父协程会等待子协程结束
//    val startTime = System.currentTimeMillis()
//    job.join()
//    val duration = System.currentTimeMillis() - startTime
//    println("duration: $duration")

    println("job children count: ${job.children.count()}")
    println("first children equals innerJob: ${job.children.first() === innerJob}")

    println("main end")
}
