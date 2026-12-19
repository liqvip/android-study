package cn.blogss.compose

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Checkbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * 单一信息源（Single Source of Truth）
 * 含义：同一份状态只在一个地方持有，所有用到它的 UI 都从这一处读取，绝不各存一份副本。
 * 为什么：如果状态在多处各存一份，就可能出现不一致——A 改了、B 没跟上，界面显示互相矛盾。只存一份，就不会有"哪个才是真的"这个问题。
 *
 * 单向数据流（Unidirectional Data Flow，UDF）
 * 含义：数据只沿一个方向流动，形成一个闭环：
 * 状态向下流（State down）：状态持有者把状态传给 UI，UI 只负责渲染，不直接改状态。
 * 事件向上流（Event up）：UI 把用户操作（点击等）以事件/回调的形式上报给持有者，由持有者决定怎么改状态。
 * 关键点：子组件永远不自己改状态，它只能"报告发生了什么"，改不改、怎么改由状态的持有者决定。
 *
 * 状态提升是同时实现这两者的手段：把状态提到父级，父级就成了唯一信息源；而"父传状态下去、子传事件上来"自然就构成了单向数据流。
 */
@Composable
fun 单一信息源和单向数据流() {
    val address by remember { mutableStateOf("深圳市") }
    // 状态向下流
    var checked by remember { mutableStateOf(true) }
    val checkChange: (checked: Boolean) -> Unit = { newChecked: Boolean ->
        if(newChecked && address.isEmpty()) {
            // 显示提示信息
        } else {
            // 状态持有者，改状态 Checkbox 不改
            checked = newChecked
        }
    }

    Box{
        // 事件向上流
        Checkbox(checked, checkChange)
    }
}