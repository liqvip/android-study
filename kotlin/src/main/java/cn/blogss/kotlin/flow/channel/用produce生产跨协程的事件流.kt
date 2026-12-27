package cn.blogss.kotlin.flow.channel

import cn.blogss.kotlin.network.NetworkManager
import kotlinx.coroutines.channels.produce
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 *
 */
fun main() {
    runBlocking {
        val receiver = produce {
            println("receiver start")
            while (isActive) {
                // 循环请求笑话
                val data = NetworkManager.jokeService.getJoke()
                send(data)
                delay(1000.milliseconds)
            }
        }

        launch {
            while (isActive) {
                // 在另外一个协程持续接收笑话接口返回的数据
                println("data: ${receiver.receive()}")
                println()
            }
        }
    }
}
