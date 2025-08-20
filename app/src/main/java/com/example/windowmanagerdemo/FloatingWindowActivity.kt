package com.example.windowmanagerdemo

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings

import android.graphics.PixelFormat
import android.os.Bundle
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch


class FloatingWindowActivity : AppCompatActivity() {
    private lateinit var windowManager: WindowManager
    private lateinit var floatingView: TextView
    private lateinit var layoutParams: WindowManager.LayoutParams
    private val scope = MainScope()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_floating)
        // 检查并申请悬浮窗权限（Android 6.0+）
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName"))
                startActivity(intent)
                finish()
                return
            }
        }
        // 创建悬浮窗管理器
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        // 创建悬浮窗视图
        floatingView = TextView(this)
        floatingView.text = "这是一个悬浮窗，支持折叠屏适配"
        floatingView.textSize = 18f
        floatingView.setBackgroundColor(0x88FFFFFF.toInt())
        floatingView.setPadding(32, 32, 32, 32)
        // 设置悬浮窗参数
        layoutParams = WindowManager.LayoutParams(
            600,
            600,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            } else {
                @Suppress("DEPRECATION")
                WindowManager.LayoutParams.TYPE_PHONE
            },
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )
        layoutParams.gravity = Gravity.TOP or Gravity.END
        layoutParams.x = 100
        layoutParams.y = 100
        // 添加悬浮窗到窗口管理器
        try {
            windowManager.addView(floatingView, layoutParams)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        // 监听折叠屏状态，动态调整悬浮窗内容
        scope.launch {
            WindowInfoTracker.getOrCreate(this@FloatingWindowActivity)
                .windowLayoutInfo(this@FloatingWindowActivity)
                .collect { layoutInfo ->
                    val foldingFeature = layoutInfo.displayFeatures.filterIsInstance<FoldingFeature>().firstOrNull()
                    if (foldingFeature != null) {
                        // 折叠屏设备，动态展示折叠状态
                        floatingView.text = "悬浮窗 - 折叠状态: ${foldingFeature.state}"
                        if (foldingFeature.state == FoldingFeature.State
                            .HALF_OPENED) {
                            // 折叠屏处于半折叠状态，悬浮窗显示在左上角
                            layoutParams.gravity = Gravity.TOP or Gravity.START
                        } else {
                            // 折叠屏处于展开（FLAT）等其他状态，悬浮窗显示在右上角
                            layoutParams.gravity = Gravity.TOP or Gravity.END
                        }
                        try {
                            windowManager.updateViewLayout(floatingView, layoutParams)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    } else {
                        // 非折叠屏设备，悬浮窗显示在右上角
                        floatingView.text = "悬浮窗 - 普通屏幕"
                        layoutParams.gravity = Gravity.TOP or Gravity.END
                        try {
                            windowManager.updateViewLayout(floatingView, layoutParams)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }
        }
        // finish Activity，避免界面遮挡悬浮窗
        //finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            windowManager.removeView(floatingView)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
