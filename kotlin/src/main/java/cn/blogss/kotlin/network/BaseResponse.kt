package cn.blogss.kotlin.network

import kotlinx.serialization.Serializable

/**
 * JokeAPI v2 的响应壳。
 *
 * 成功（amount > 1）：{"error":false,"amount":2,"jokes":[{...},{...}]}
 * 失败：             {"error":true,"code":106,"message":"No matching joke found"}
 *
 * 所有字段都给默认值，配合 Json { ignoreUnknownKeys = true }，字段缺失也不会解析失败。
 */
@Serializable
data class BaseResponse<T>(
    val error: Boolean = false,
    val amount: Int = 0,
    /** T 传 List<Joke>，这里就是笑话列表 */
    val jokes: T? = null,
    val code: Int = 0,
    val message: String? = null
)
