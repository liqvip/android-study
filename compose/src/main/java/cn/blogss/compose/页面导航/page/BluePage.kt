package cn.blogss.compose.页面导航.page

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import cn.blogss.compose.页面导航.vm.BluePageEvent
import cn.blogss.compose.页面导航.vm.BluePageViewModel


@Composable
fun BluePage(text: String, vm: BluePageViewModel = viewModel()) {
    val name by vm.name.collectAsStateWithLifecycle()

    Box(Modifier.background(Color.Blue).fillMaxWidth()) {
        Column {
            Text(text, fontSize = 25.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("姓名:", Modifier.padding(end = 10.dp), fontSize = 20.sp)
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        vm.onEvent(BluePageEvent.OnNameChange(it))
                    },
                    singleLine = true
                )
            }
        }
    }
}

@Preview
@Composable
fun BluePagePreview(){
    BluePage("green page")
}