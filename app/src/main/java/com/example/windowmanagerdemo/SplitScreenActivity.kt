package com.example.windowmanagerdemo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.window.layout.WindowInfoTracker
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class SplitScreenActivity : AppCompatActivity() {
    private val scope = MainScope()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this)
        setContentView(textView)
        scope.launch {
            WindowInfoTracker.getOrCreate(this@SplitScreenActivity)
                .windowLayoutInfo(this@SplitScreenActivity)
                .collect { layoutInfo ->
                    val isInMultiWindow = this@SplitScreenActivity.isInMultiWindowMode
                    textView.text = if (isInMultiWindow) "分屏模式" else "普通模式"
                }
        }
    }
}
