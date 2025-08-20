package com.example.windowmanagerdemo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.window.layout.WindowMetricsCalculator

/**
 * 自由窗口场景演示
 *
 * 本页面演示如何获取当前窗口的尺寸和位置，
 * 实现自由窗口（如 PC 模式、浮窗模式）下的布局适配。
 *
 * 适用于需要支持窗口缩放和拖动的场景。
 *
 * 说明：
 * - 自由窗口模式是指应用窗口可以在屏幕上自由缩放、拖动，类似 PC 上的窗口操作。
 * - 在 Android 平板、部分大屏设备或 PC 模式下，应用可能以浮窗或自由窗口形式运行。
 * - 通过 WindowManager 的 WindowMetricsCalculator，可以获取当前 Activity 的窗口尺寸（bounds），
 *   用于动态调整布局，保证在不同窗口大小和位置下都能有良好体验。
 * - 例如：窗口变小时自动切换为紧凑布局，窗口变大时显示更多内容。
 */
class FreeFormCaseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this)
        setContentView(textView)
        // 获取当前窗口的尺寸和位置
        val windowMetrics = WindowMetricsCalculator.getOrCreate().computeCurrentWindowMetrics(this)
        val bounds = windowMetrics.bounds

        // 展示自由窗口模式及窗口尺寸说明
        textView.text = buildString {
            append("自由窗口模式\n")
            append("窗口尺寸: $bounds\n")
            append("\n说明：\n")
            append("- 自由窗口模式是指应用窗口可以在屏幕上自由缩放、拖动，类似 PC 上的窗口操作。\n")
            append("- 通过 WindowManager 可获取窗口尺寸并动态调整布局，适配不同窗口大小。")
        }
    }
}
