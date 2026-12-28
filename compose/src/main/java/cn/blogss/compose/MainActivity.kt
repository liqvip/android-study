package cn.blogss.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cn.blogss.compose.mvvm.TaskRoute
import cn.blogss.compose.ui.theme.AndroidStudyTheme
import cn.blogss.compose.页面导航.Compose的页面导航Navigation3
import cn.blogss.compose.页面导航.保存返回堆栈
import cn.blogss.compose.页面导航.将ViewModel的作用域限定在单个页面

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidStudyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
//        MutableState和代理属性by关键字()
//        传统界面在compose中的等价物()
//                        Modifier到底是什么强大又难懂的核心概念()
//                        var count by remember { mutableIntStateOf(0) }
//                        无状态和状态提升(count, {count++})
//                        TaskRoute()
//                        Compose的页面导航Navigation3()
//                        保存返回堆栈()
                        将ViewModel的作用域限定在单个页面()
                    }
                }
            }
        }
    }
}

@BasePreview
@Composable
fun GreetingPreview() {

//        MutableState和代理属性by关键字()
//        传统界面在compose中的等价物()
//        Modifier到底是什么强大又难懂的核心概念()
//        单一信息源和单向数据流()
//    MaterialTheme定制MaterialDesign()
}