package com.example.windowmanagerdemo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import androidx.window.layout.WindowLayoutInfo
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class FoldingFeatureActivity : AppCompatActivity() {
    private val scope = MainScope()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this)
        setContentView(textView)
        scope.launch {
            WindowInfoTracker.getOrCreate(this@FoldingFeatureActivity)
                .windowLayoutInfo(this@FoldingFeatureActivity)
                .collect { layoutInfo ->
                    val foldingFeature = layoutInfo.displayFeatures
                        .filterIsInstance<FoldingFeature>()
                        .firstOrNull()
                    textView.text = foldingFeature?.toString() ?: "无折叠特征"
                }
        }
    }
}
