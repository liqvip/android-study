package cn.blogss.kotlin.协程

import cn.blogss.kotlin.dto.Joke
import cn.blogss.kotlin.network.BaseResponse
import cn.blogss.kotlin.network.NetworkManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.suspendCancellableCoroutine
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine
import kotlin.time.Duration.Companion.milliseconds

fun main(){

    // 2个方法，将回调格式的 api 转换成挂起函数
    // 1. suspendCoroutine 包住回调
    // 2. suspendCancellableCoroutine 可取消的

    runBlocking {
        // 一般不用这个函数
        val joke1 = suspendCoroutine {
            NetworkManager.jokeService.getJoke2().enqueue(object : Callback<BaseResponse<List<Joke>>?> {
                override fun onResponse(
                    call: Call<BaseResponse<List<Joke>>?>,
                    response: Response<BaseResponse<List<Joke>>?>
                ) {
                    it.resume(response.body()!!)
                }

                override fun onFailure(call: Call<BaseResponse<List<Joke>>?>, t: Throwable) {
                    it.resumeWithException(t)
                }
            })
        }

        println("joke1: $joke1")

        val job = launch {
            try {
                val joke2 = callbackToCancellableCoroutine()
                println("joke2: $joke2")
            } catch (e: Exception) {
                // 打印异常
                println("Exception: $e")
            }
        }

        delay(100.milliseconds) // 让子协程先启动
        // 取消协程
        job.cancel()

    }
}

suspend fun callbackToCancellableCoroutine(): BaseResponse<List<Joke>>{
    return suspendCancellableCoroutine {
        NetworkManager.jokeService.getJoke2().enqueue(object : Callback<BaseResponse<List<Joke>>?> {
            override fun onResponse(
                call: Call<BaseResponse<List<Joke>>?>,
                response: Response<BaseResponse<List<Joke>>?>
            ) {
                it.resume(response.body()!!)
            }

            override fun onFailure(call: Call<BaseResponse<List<Joke>>?>, t: Throwable) {
                it.resumeWithException(t)
            }
        })

    }
}