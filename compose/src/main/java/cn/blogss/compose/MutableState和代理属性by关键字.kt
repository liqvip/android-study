package cn.blogss.compose

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * 使用 MutableState 自动更新更新界面
 */
@SuppressLint("UnrememberedMutableState")
@Composable
fun MutableState和代理属性by关键字(){
    /**
     *  name 是 MutableState对象，使用的时候需要加 .value
     *  使用 by 关键字的时候，不需要加 .value，因为用的是 kotlin 的属性委托语法，左边变量的读取和写入由代理对象负责
     *  代理对象需要实现 getValue 和 setValue 方法，这2个方法是 MutableState 对象的扩展函数
     *  remember 函数会把对象缓存在内存中，重组时直接复用旧对象，不再重新初始化。
     *
     *  注意:
     *  by 关键字虽然简单，可以省略 .value 的写法，但有的时候不能用 by，比如将 by 左边的变量赋值给另外一个变量，
     *  这个新的变量会丢失订阅性，这个使用应该使用 = 号
     */
//    val name = mutableStateOf("小明")
//    var name by mutableStateOf("小明")
    var name by remember { mutableStateOf("小明") }

    Box(Modifier.safeContentPadding()) {
        Text(name, modifier = Modifier.clickable {
            name = "小王"
        }.padding(8.dp))
    }


}
