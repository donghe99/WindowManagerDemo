package com.example.windowmanagerdemo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

/**
 * 折叠屏场景演示
 *
 * 本页面演示如何使用 Jetpack WindowManager 检测设备是否为折叠屏，
 * 获取折叠状态（展开、半折叠、折叠）和铰链位置。
 *
 * 适用于需要根据折叠状态动态调整布局的场景。
 */
class FoldScreenCaseActivity : AppCompatActivity() {
    private val scope = MainScope()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this)
        setContentView(textView)
        scope.launch {
            WindowInfoTracker.getOrCreate(this@FoldScreenCaseActivity)
                .windowLayoutInfo(this@FoldScreenCaseActivity)
                .collect { layoutInfo ->
                    val foldingFeature = layoutInfo.displayFeatures.filterIsInstance<FoldingFeature>().firstOrNull()
                    textView.text = if (foldingFeature != null) {
                        "折叠屏状态: ${foldingFeature.state}\n铰链位置: ${foldingFeature.bounds}"
                    } else {
                        "当前不是折叠屏设备"
                    }
                }
        }
    }
}
