package cn.blogss.compose.页面导航

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import cn.blogss.compose.页面导航.page.BluePage
import cn.blogss.compose.页面导航.page.GreenPage

/**
 * 背景：
 *  viewModel() 会找最近的 ViewModelStoreOwner，通常就是 Activity。单 Activity 架构下，
 *  所有页面的 ViewModel 都挂在同一个 Activity 上，只有 Activity 销毁才清理
 *
 *  Navigation 3 的做法
 *  lifecycle-viewmodel-navigation3 提供了一个 NavEntryDecorator（装饰器）。
 *  可以给返回堆栈里的每个 NavEntry 配一个独立的 ViewModelStoreOwner
 *  于是 viewModel() 拿到的实例就绑定到这个具体 entry 上：entry 入栈时创建，entry 被 pop 出栈时随之一并清除
 */
@Composable
fun 将ViewModel的作用域限定在单个页面() {
    val backStack = rememberNavBackStack(PageA)
    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            // 管 rememberSaveable 状态（滚动位置、输入框内容等）按 entry 保存恢复。
            rememberSaveableStateHolderNavEntryDecorator(),
            // 提供按 entry 隔离的 ViewModel 存储
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = { key ->
            when(key) {
                is PageA -> NavEntry(key) {
                    GreenPage("Welcome to Nav3") {
                        Button(onClick = {
                            // 将一个 key 推入返回堆栈中
                            backStack.add(PageB("123"))
                        }) {
                            Text("Click to navigate")
                        }
                    }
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