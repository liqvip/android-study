package cn.blogss.compose

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

/**
 * 无状态：指一个组合函数自己不保存状态，它所需的数据全部通过参数传入，事件也通过回调参数向外暴露。
 * 状态提升：指把状态从组件内部移到它的调用方（父组件），让组件变成无状态，父组件持有状态并向下传递。
 * 为什么这么做：单一数据源，状态只有一份，避免出现多个副本不一致。
 */
@Composable
fun 无状态和状态提升(count: Int, // // 状态从外部传入
                     onIncrement: () -> Unit) {

    Button(onClick = onIncrement) {
        Text("Count: $count")
    }
}