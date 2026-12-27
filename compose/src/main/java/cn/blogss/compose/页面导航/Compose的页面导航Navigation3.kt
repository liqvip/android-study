package cn.blogss.compose.页面导航

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay

/**
 * Navigation 3 是一个专为与 Compose 搭配使用而设计的导航库
 * [了解并实现基本功能](https://developer.android.com/guide/navigation/navigation-3/basics?hl=zh-cn)
 *
 * 在 Navigation 3 中，返回堆栈实际上不包含内容。而是包含对内容的引用，称为键(key)。
 * 键可以是任何类型，但通常是简单的可序列化数据类
 *
 *
 */

data object Home
data class Product(val id: String)

@Composable
fun Compose的页面导航Navigation3() {
    // 1. 创建一个返回堆栈
    val backStack = remember { mutableStateListOf<Any>(Home) }

    // 2. 使用 NavDisplay 显示返回堆栈
    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        // 直接使用 lambda 表达式来将 key 转换为 NavEntry
        entryProvider = { key ->
            when(key) {
                // 导航内容使用 NavEntry 来建模
                is Home -> NavEntry(key) {
                    ContentGreen("Welcome to Nav3") {
                        Button(onClick = {
                            // 将一个 key 推入返回堆栈中
                            backStack.add(Product("123"))
                        }) {
                            Text("Click to navigate")
                        }
                    }
                }


                is Product -> NavEntry(key) {
                    ContentBlue("Product ${key.id} ")
                }

                else -> NavEntry(Unit) {
                    Text("UnKnown route")
                }
            }
        }
    )
}

@Composable
fun ContentGreen(text: String, content: @Composable () -> Unit) {
    Box(Modifier.background(Color.Green).fillMaxSize()) {
        Column {
            Text(text)
            HorizontalDivider()
            content()
        }
    }
}

@Composable
fun ContentBlue(text: String) {
    Box(Modifier.background(Color.Blue).fillMaxSize()) {
        Column {
            Text(text)
        }
    }
}

@Preview
@Composable
fun Compose的页面导航Navigation3Preview(){
    Compose的页面导航Navigation3()
}
