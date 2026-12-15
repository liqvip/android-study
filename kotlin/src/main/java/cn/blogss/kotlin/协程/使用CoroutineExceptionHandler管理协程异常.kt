package cn.blogss.kotlin.协程

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.time.Duration.Companion.milliseconds

fun main(){
    runBlocking {
        val handler= CoroutineExceptionHandler { _, exception ->
            println("Caught $exception")
        }

        val scope = CoroutineScope(EmptyCoroutineContext)

        // handler 只能设置给最外层的父协程
        // 不能使用 try-catch 包裹 launch，这样是捕获不到异常的，包在 launch 外面，只是捕获协程启动的过程
        val job = scope.launch(handler) {
            launch {
                throw RuntimeException("Error!")
            }
        }

        delay(1000.milliseconds)
    }
}
