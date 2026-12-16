package cn.blogss.compose

import androidx.compose.runtime.Composable

@Composable
fun 组合重组作用域和remember(){
    /**
     * 组合过程：Compose 首次运行 @Composable 函数时建立的 UI 结构记录（对应节点树与依赖关系），也是渲染流程“组合 → 布局 → 绘制”的起点
     * 重组：读取的 State<T> 等状态改变时，Compose 重新调用依赖该状态的可组合项并同步变更，是更新组合的唯一方式。
     * 状态保留：重组时局部变量会重算，需用 remember 等机制在组合内保留状态
     *
     * remember() 函数是用来防止重组过程变量被重复初始化的
     */
}