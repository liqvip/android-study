package cn.blogss.compose.mvvm

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** 任务实体：MVVM 中的 Model */
data class Task(
    val id: Long,
    val title: String,
    val done: Boolean = false,
)

/**
 * Repository：数据层，任务数据的唯一来源。
 *
 * 要点：
 * 1. 内部用 MutableStateFlow 保存数据（模拟 Room / 网络），对外只暴露只读的 Flow；
 * 2. ViewModel 订阅这个 Flow，数据变化时所有订阅者自动收到新值；
 * 3. 写操作是 suspend 函数，模拟异步 IO，写完后 Flow 自动推送新列表。
 */
class TaskRepository {

    private val tasks = MutableStateFlow(
        listOf(
            Task(1L, "学习 Compose 基础"),
            Task(2L, "理解 ViewModel 与 StateFlow"),
            Task(3L, "掌握 Flow 操作符"),
        )
    )

    /** StateFlow 是热流：新订阅者会立刻收到当前最新值 */
    fun observeTasks(): Flow<List<Task>> = tasks.asStateFlow()

    suspend fun addTask(title: String) {
        delay(300) // 模拟写库耗时
        tasks.update { current -> current + Task(System.currentTimeMillis(), title) }
    }

    suspend fun toggleTask(id: Long) {
        tasks.update { current ->
            current.map { task -> if (task.id == id) task.copy(done = !task.done) else task }
        }
    }
}
