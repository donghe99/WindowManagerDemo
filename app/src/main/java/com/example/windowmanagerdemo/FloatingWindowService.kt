package com.example.windowmanagerdemo

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.provider.Settings
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
import androidx.window.layout.FoldingFeature
import androidx.window.layout.WindowInfoTracker
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class FloatingWindowService : Service() {
    private lateinit var windowManager: WindowManager
    private lateinit var floatingView: TextView
    private lateinit var layoutParams: WindowManager.LayoutParams
    private val scope = MainScope()

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // 检查悬浮窗权限
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                stopSelf()
                return START_NOT_STICKY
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
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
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
    // Service 不是 UI Context，不能直接监听折叠屏状态
    // 如需适配折叠屏，请在 Activity 中监听并通过广播/回调通知 Service
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            windowManager.removeView(floatingView)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
