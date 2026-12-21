package cn.blogss.compose.mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** 页面渲染所需的全部状态：不可变，由 ViewModel 生成 */
data class TaskUiState(
    val query: String = "",
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = true,
)

/** View -> ViewModel：把用户操作描述成事件，页面不直接改状态 */
sealed interface TaskEvent {
    data class OnQueryChange(val query: String) : TaskEvent
    data class OnAddTask(val title: String) : TaskEvent
    data class OnToggleTask(val id: Long) : TaskEvent
}

/**
 * ViewModel：把 Repository 的 Flow 转换成页面可直接渲染的 UiState。
 *
 * - StateFlow：描述"当前状态"，可以重复读取，新订阅者拿到最新值；
 * - SharedFlow：描述"一次性事件"（如 Snackbar 提示），不保留给后来的订阅者；
 * - 页面只做两件事：订阅 StateFlow 显示状态、调用 onEvent 上报事件。这就是单向数据流。
 */
@OptIn(FlowPreview::class)
class TaskViewModel(
    private val repository: TaskRepository = TaskRepository(),
) : ViewModel() {

    // 搜索词单独保存：输入时立即更新 UI，过滤列表则走 debounce
    private val _query = MutableStateFlow("")

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<String>()
    val effect: SharedFlow<String> = _effect.asSharedFlow()

    init {
        viewModelScope.launch {
            // combine：任一上游发射新值就重新计算；debounce：停止输入 300ms 后才过滤
            combine(
                repository.observeTasks(),
                _query.debounce(300),
            ) { tasks, query ->
                tasks.filter { it.title.contains(query, ignoreCase = true) }
            }.collect { filtered ->
                _uiState.update { it.copy(tasks = filtered, isLoading = false) }
            }
        }
    }

    /** 页面唯一的入口：所有用户操作都通过事件进来 */
    fun onEvent(event: TaskEvent) {
        when (event) {
            is TaskEvent.OnQueryChange -> {
                _query.value = event.query
                _uiState.update { it.copy(query = event.query) }
            }

            is TaskEvent.OnAddTask -> viewModelScope.launch {
                if (event.title.isNotBlank()) {
                    val title = event.title.trim()
                    repository.addTask(title)
                    _effect.emit("已添加：$title")
                }
            }

            is TaskEvent.OnToggleTask -> viewModelScope.launch {
                repository.toggleTask(event.id)
            }
        }
    }
}
