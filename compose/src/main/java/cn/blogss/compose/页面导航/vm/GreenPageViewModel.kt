package cn.blogss.compose.页面导航.vm

import android.util.Log
import androidx.lifecycle.ViewModel

class GreenPageViewModel: ViewModel() {


    companion object {
        private const val TAG = "GreenPageViewModel"
    }
    override fun onCleared() {
        super.onCleared()
        Log.d(TAG, "onCleared:")
    }
}