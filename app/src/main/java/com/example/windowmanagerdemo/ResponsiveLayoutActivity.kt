package com.example.windowmanagerdemo

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

/**
 * 响应式布局场景演示
 *
 * 本页面演示什么是响应式布局，以及如何在折叠屏设备上实现响应式布局。
 *
 * 响应式布局（Responsive Layout）是指应用的界面能够根据设备的屏幕尺寸、形态、方向和窗口状态自动调整和适配，
 * 从而在不同设备（如手机、平板、折叠屏）和不同窗口环境（如分屏、自由窗口）下都能有良好的用户体验。
 *
 * 在折叠屏设备上，响应式布局的典型表现有：
 * - 展开时显示更多内容或采用多栏布局（如平板模式）。
 * - 折叠或半折叠时自动切换为单栏、分栏或避开铰链区域，防止内容被遮挡或分割。
 * - 根据折叠状态动态调整控件大小、排列方式和交互逻辑。
 *
 * Jetpack WindowManager 可以帮助你检测折叠状态和铰链信息，实现真正的响应式布局。
 */
class ResponsiveLayoutActivity : AppCompatActivity() {
    private val scope = MainScope()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val infoText = TextView(this)
        infoText.text = "响应式布局演示\n\n" +
            "响应式布局是指应用界面能根据设备形态和窗口状态自动调整。\n" +
            "在折叠屏设备上，展开时可多栏显示，折叠时自动分栏或避开铰链。\n" +
            "本页面会根据折叠状态动态调整内容布局。\n"
        layout.addView(infoText)

        val leftText = TextView(this)
        val rightText = TextView(this)
        val stateText = TextView(this)
        layout.addView(leftText)
        layout.addView(rightText)
        layout.addView(stateText)
        setContentView(layout)

        // 示例：动态调整控件属性，体现响应式布局
        leftText.textSize = 18f
        rightText.textSize = 18f
        leftText.setPadding(0, 24, 0, 24)
        rightText.setPadding(0, 24, 0, 24)
        stateText.setTextColor(android.graphics.Color.parseColor("#00796B"))

        // 可根据窗口宽度动态调整字体大小（如在大屏或展开状态下字体更大）
        val displayMetrics = resources.displayMetrics
        val screenWidthDp = displayMetrics.widthPixels / displayMetrics.density
        if (screenWidthDp > 600) {
            leftText.textSize = 22f
            rightText.textSize = 22f
        }
        scope.launch {
            WindowInfoTracker.getOrCreate(this@ResponsiveLayoutActivity)
                .windowLayoutInfo(this@ResponsiveLayoutActivity)
                .collect { layoutInfo ->
                    val foldingFeature = layoutInfo.displayFeatures.filterIsInstance<FoldingFeature>().firstOrNull()
                    if (foldingFeature != null) {
                        stateText.text = "检测到折叠屏设备，折叠状态: ${foldingFeature.state}\n铰链位置: ${foldingFeature.bounds}"
                        if (foldingFeature.state == FoldingFeature.State.HALF_OPENED) {
                            leftText.text = "左栏内容（折叠屏分栏）"
                            rightText.text = "右栏内容（折叠屏分栏）"
                        } else {
                            leftText.text = "全部内容（展开或普通屏）"
                            rightText.text = ""
                        }
                    } else {
                        stateText.text = "当前为普通屏幕设备或未检测到折叠特征。"
                        leftText.text = "全部内容（普通屏）"
                        rightText.text = ""
                    }
                }
        }
    }
}
