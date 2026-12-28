package cn.blogss.compose.页面导航

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import cn.blogss.compose.页面导航.page.BluePage
import cn.blogss.compose.页面导航.page.GreenPage
import kotlinx.serialization.Serializable

/**
 * 在发生配置变更（比如屏幕旋转或者切换系统语言等），app 进程被系统杀死后，保存返回堆栈能让
 * 页面打开之后，重新回到刚才的导航状态
 *
 * 原理: Compose 的 saved state 机制会把返回堆栈的 key 序列化存起来, app 回来时再反序列化
 * 出 key 列表，然后交给 entryProvider 重新把对应界面画出来
 *
 * 使用条件
 * 1. 实现 NavKey 接口：一个标记接口，相当于给库盖个章「这个 key 允许被保存」。
 * 2. 加 @Serializable 注解：kotlinx.serialization 靠它生成序列化器，才能把对象转成可存取的数据。
 */

@Serializable
data object PageA: NavKey

@Serializable
data class PageB(val id: String): NavKey

@Composable
fun 保存返回堆栈() {
    val backStack = rememberNavBackStack(PageA)
    NavDisplay(
        backStack = backStack,
        entryProvider = { key ->
            when(key) {
                is PageA -> NavEntry(key) {
                    GreenPage("Welcome to Nav3", content =  {
                        Button(onClick = {
                            // 将一个 key 推入返回堆栈中
                            backStack.add(PageB("123"))
                        }) {
                            Text("Click to navigate")
                        }
                    })
                }
                is PageB -> NavEntry(key) {
                    BluePage("Product ${key.id} ")
                }

                else -> NavEntry(key) {
                    Text("UnKnown route")
                }
            }
        }
    )
}

@Preview
@Composable
fun 保存返回堆栈Preview(){
    保存返回堆栈()
}