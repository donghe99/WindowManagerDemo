package com.example.windowmanagerdemo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.window.layout.WindowInfoTracker
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class WindowLayoutActivity : AppCompatActivity() {
    private val scope = MainScope()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this)
        setContentView(textView)
        scope.launch {
            WindowInfoTracker.getOrCreate(this@WindowLayoutActivity)
                .windowLayoutInfo(this@WindowLayoutActivity)
                .collect { layoutInfo ->
                    textView.text = layoutInfo.toString()
                }
        }
    }
}
