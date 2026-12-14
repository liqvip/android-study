package cn.blogss.kotlin.network.service

import cn.blogss.kotlin.dto.Joke
import cn.blogss.kotlin.network.BaseResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface JokeService {

    /**
     * GET https://v2.jokeapi.dev/joke/Any?amount=3&type=single&safe-mode=true
     *
     * 两个坑：
     * 1. amount 必须 >= 2。amount=1（或不传 amount）时接口返回的是单个对象而不是 jokes 数组，直接反序列化会失败。
     * 2. safe-mode 只接受 true / false，不能传空值（`safe-mode=`），否则请求会失败。
     */
    @GET("joke/Any")
    suspend fun getJoke(
        @Query("amount") amount: Int = 3,
        @Query("type") type: String = "single",
        @Query("safe-mode") safeMode: Boolean = true
    ): BaseResponse<List<Joke>>

    /**
     * 回调型接口
     */
    @GET("joke/Any")
    fun getJoke2(
        @Query("amount") amount: Int = 3,
        @Query("type") type: String = "single",
        @Query("safe-mode") safeMode: Boolean = true
    ): Call<BaseResponse<List<Joke>>>
}
