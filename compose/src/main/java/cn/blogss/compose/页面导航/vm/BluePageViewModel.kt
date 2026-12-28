package cn.blogss.compose.页面导航.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

sealed interface BluePageEvent {
    data class OnNameChange(val name: String): BluePageEvent
}
class BluePageViewModel: ViewModel() {
    private val _name = MutableStateFlow("")
    val name = _name.asStateFlow()

    companion object {
        private const val TAG = "BluePageViewModel"
    }

    fun onEvent(event: BluePageEvent){
        when(event) {
            is BluePageEvent.OnNameChange -> {
                _name.update { event.name }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        Log.d(TAG, "onCleared: ")
    }
}