package cn.blogss.compose

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cn.blogss.compose.ui.theme.AndroidStudyTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun 动画即状态之Compose动态UI核心基础() {
    AndroidStudyTheme {
        var paddingX by remember { mutableStateOf(0.dp) }
//        val scope = rememberCoroutineScope()
        val animatePaddingX by animateDpAsState(paddingX)

        Card(Modifier.size(200.dp)) {
            Button({
//                scope.launch {
//                    (1..100).forEach {
//                        delay(10.milliseconds)
//                        paddingX += 1.dp
//                    }
//                }
                paddingX = 100.dp
            }, Modifier.padding(start = animatePaddingX)) {
                Text("Android Study")
            }
        }

    }
}