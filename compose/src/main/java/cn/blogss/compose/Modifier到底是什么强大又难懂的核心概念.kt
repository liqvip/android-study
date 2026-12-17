package cn.blogss.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Modifier到底是什么强大又难懂的核心概念(){
    /**
     * 1. 先写的 Modifier 会被先应用，之后设置的 Modifier 是基于左边的 Modifier 应用之后的结果
     *  Modifier 是顺序敏感的，并且多次调用 Modifier 的同一个函数不会覆盖
     *
     * 2. Modifier 用来设置组件的通用属性，而函数参数用来设置特有的属性
     */
    var text by remember { mutableStateOf("Modifier 到底是什么") }

    // 先设置的 padding 会被先应用，这个等价于传统的 view 的 margin
    Column(Modifier.padding(8.dp)
        .fillMaxWidth()
        .background(Color.LightGray, RoundedCornerShape(12.dp))
        .safeDrawingPadding()) {
        Image(painterResource(R.drawable.ic_launcher_background),
            contentDescription = "Modifier到底是什么",
            Modifier.clip(CircleShape))
        Text(text, Modifier.clickable {
            text = "Modifier 是用来设置组件的通用属性的"
        }, fontSize = 20.sp, color = Color.Red)
        Button({

        }, modifier = Modifier.width(200.dp).height(100.dp)) {
            Text("跳转" , fontSize = 20.sp)
        }
    }
}