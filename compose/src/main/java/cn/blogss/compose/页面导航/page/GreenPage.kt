package cn.blogss.compose.页面导航.page

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import cn.blogss.compose.页面导航.vm.GreenPageViewModel

@Composable
fun GreenPage(text: String, vm: GreenPageViewModel = viewModel(), content: @Composable () -> Unit) {

    Box(Modifier.background(Color.Green).fillMaxSize()) {
        Column {
            Text(text)
            HorizontalDivider()
            content()
        }
    }
}

@Preview
@Composable
fun GreenPagePreview(){
    GreenPage("green page") {

    }
}