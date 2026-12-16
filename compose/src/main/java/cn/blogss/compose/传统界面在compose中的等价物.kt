package cn.blogss.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Column,Row -> LinearLayout
 * Box -> FrameLayout
 * Image, Button, Text
 * Modifier.verticalScroll -> ScrollView
 * HorizontalPager -> ViewPager2
 */
@Composable
fun 传统界面在compose中的等价物() {
    var name by remember { mutableStateOf("小明") }
    var btnText by remember { mutableStateOf("点我") }
    val nums = (1..100).toList()

    Column(Modifier.safeDrawingPadding()) {
        Text(name, Modifier.background(Color.Blue), fontSize = 28.sp, fontWeight = FontWeight.Black)
        Button({
            btnText = "点了!"
        }) {
            Text(btnText)
        }
        Image(painterResource(R.drawable.ic_launcher_background), contentDescription = "图片", Modifier.width(50.dp).height(50.dp))

        // 垂直列表，不会一次性加载数据
        LazyColumn(Modifier.background(Color.Gray).fillMaxWidth().height(200.dp)) {
            item { Text("头部") }
            items(nums) {
                Text("第 $it 项")
            }
            item { Text("底部") }
        }

        // 垂直滑动
        Column(Modifier.background(Color.Red).height(100.dp).verticalScroll(rememberScrollState())) {
            for(num in nums) {
                Text("第 $num 项")
            }
        }

        // 可以横向滑动的分页组件
        HorizontalPager(rememberPagerState{ 4 }) {
            Box(
                Modifier.fillMaxWidth().height(50.dp).background(Color.Cyan),
                contentAlignment = Alignment.Center
            ) {
                Text("Page: $it")
            }
        }
    }
}