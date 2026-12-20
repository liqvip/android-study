package cn.blogss.compose

import android.content.res.Configuration
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import cn.blogss.compose.ui.theme.AndroidStudyTheme

/**
 * Material3 的颜色方案有 2 种
 * 1. 静态颜色
 * 2. 动态配色，根据用户的壁纸等动态生成主题色，android 12及其以上支持
 */



@Preview(name = "lightGreen", wallpaper = Wallpapers.GREEN_DOMINATED_EXAMPLE)
@Preview(name = "lightRed", wallpaper = Wallpapers.RED_DOMINATED_EXAMPLE)
@Preview(name = "darkGreen", uiMode = Configuration.UI_MODE_NIGHT_YES,
    wallpaper = Wallpapers.GREEN_DOMINATED_EXAMPLE)
@Preview(name = "darkRed", uiMode = Configuration.UI_MODE_NIGHT_YES,
    wallpaper = Wallpapers.RED_DOMINATED_EXAMPLE)
@Composable
fun MaterialTheme定制MaterialDesign() {
    AndroidStudyTheme {
        Button({}) {
            Text("Android Study")
        }
    }
}