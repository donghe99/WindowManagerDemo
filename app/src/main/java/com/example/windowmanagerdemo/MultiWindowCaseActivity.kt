package com.example.windowmanagerdemo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

import androidx.window.layout.WindowMetricsCalculator

/**
 * 分屏/多窗口场景演示
 *
 * 本页面演示如何检测当前 Activity 是否处于分屏或多窗口模式，
 * 并根据模式动态调整布局。
 *
 * 适用于需要兼容分屏和多任务环境的应用。
 *
 * 分屏模式是指用户可以在同一屏幕上同时运行两个或多个应用，应用窗口会被系统分割。
 * 多窗口模式（如自由窗口/浮窗）是指应用可以以窗口形式自由缩放和拖动。
 * 通过 WindowManager 可检测当前 Activity 是否处于分屏或多窗口状态，并根据实际窗口大小和位置动态调整 UI，保证在多任务环境下也有良好体验。
 */
class MultiWindowCaseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val textView = TextView(this)
        setContentView(textView)
        // 检测是否处于分屏或多窗口模式
        val isMultiWindow = isInMultiWindowMode

        // 获取当前窗口的尺寸和位置
        val windowMetrics = WindowMetricsCalculator.getOrCreate().computeCurrentWindowMetrics(this)
        val bounds = windowMetrics.bounds

        // 展示分屏/多窗口状态和窗口尺寸
        textView.text = buildString {
            append(if (isMultiWindow) {
                "当前处于分屏/多窗口模式\n"
            } else {
                "当前为普通窗口模式\n"
            })
            append("窗口尺寸: $bounds\n")
            append("\n说明：\n")
            append("- 分屏模式是指用户可以在同一屏幕上同时运行两个或多个应用，应用窗口会被系统分割。\n")
            append("- 多窗口模式（如自由窗口/浮窗）是指应用可以以窗口形式自由缩放和拖动。\n")
            append("- 通过 WindowManager 可检测当前 Activity 是否处于分屏或多窗口状态，并根据实际窗口大小和位置动态调整 UI，保证在多任务环境下也有良好体验。")
        }
    }
}
