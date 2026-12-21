package cn.blogss.compose.mvvm

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import cn.blogss.compose.BasePreview

/**
 * 有状态页面（Route）：负责拿 ViewModel、把 Flow 收集成状态、把用户操作转成事件。
 * 它自己不保存业务状态，状态全部来自 ViewModel。
 */
@Composable
fun TaskRoute(
    modifier: Modifier = Modifier,
    viewModel: TaskViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    // SharedFlow 的一次性事件：随生命周期开始/停止收集，避免后台弹提示
    LaunchedEffect(Unit) {
        viewModel.effect.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    TaskScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        modifier = modifier,
        snackbarHostState = snackbarHostState,
    )
}

/**
 * 无状态页面：只负责渲染 UiState、把用户操作以事件上报。
 * 数据全部通过参数传入，因此 Preview 和测试都很简单。
 */
@Composable
fun TaskScreen(
    uiState: TaskUiState,
    onEvent: (TaskEvent) -> Unit,
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState? = null,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = { snackbarHostState?.let { SnackbarHost(it) } },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.query,
                onValueChange = { onEvent(TaskEvent.OnQueryChange(it)) },
                label = { Text("搜索任务") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
            )

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = { onEvent(TaskEvent.OnAddTask("新任务 ${System.currentTimeMillis() % 1000}")) },
                modifier = Modifier.align(Alignment.End),
            ) {
                Text("添加任务")
            }

            Spacer(Modifier.height(8.dp))
            if (uiState.isLoading) {
                CircularProgressIndicator()
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(uiState.tasks, key = { it.id }) { task ->
                        TaskItem(
                            task = task,
                            onToggle = { onEvent(TaskEvent.OnToggleTask(task.id)) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TaskItem(
    task: Task,
    onToggle: () -> Unit,
) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(checked = task.done, onCheckedChange = { onToggle() })
            Text(text = task.title)
        }
    }
}

@BasePreview
@Composable
fun TaskScreenPreview() {
    TaskScreen(
        uiState = TaskUiState(
            query = "Flow",
            tasks = listOf(
                Task(1L, "学习 Flow"),
                Task(2L, "学习 Compose", done = true),
            ),
            isLoading = false,
        ),
        onEvent = {},
    )
}
