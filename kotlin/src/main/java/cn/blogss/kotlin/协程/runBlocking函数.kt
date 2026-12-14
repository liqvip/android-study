package cn.blogss.kotlin.协程

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 * 1. runBlocking 会阻塞当前调用它的线程
 * 2. 不需要提供 CoroutineContext
 * 3. block 内部提供启动协程的环境(CoroutineScope)
 */
fun main(){
    runBlocking {
        launch {
            delay(1000.milliseconds)
            println("Hi")
        }
    }
}
