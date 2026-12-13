package cn.blogss.kotlin.dto

import kotlinx.serialization.Serializable

@Serializable
data class Joke(
    val id: Int = 0,
    val category: String = "",
    /** single：整句；twopart：一问一答 */
    val type: String = "",
    /** type = "single" 时有值 */
    val joke: String? = null,
    /** type = "twopart" 时有值 */
    val setup: String? = null,
    val delivery: String? = null,
    val safe: Boolean = true,
    val lang: String = "en",
    val flags: Flags? = null
) {
    /** 两种格式统一取文案，方便直接打印 */
    val text: String
        get() = joke ?: listOfNotNull(setup, delivery).joinToString("\n")
}

@Serializable
data class Flags(
    val nsfw: Boolean = false,
    val religious: Boolean = false,
    val political: Boolean = false,
    val racist: Boolean = false,
    val sexist: Boolean = false,
    val explicit: Boolean = false
)
