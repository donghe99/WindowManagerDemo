
package com.example.windowmanagerdemo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<android.widget.Button>(R.id.btnFoldingFeature)?.setOnClickListener {
            startActivity(android.content.Intent(this, FoldingFeatureActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnSplitScreen)?.setOnClickListener {
            startActivity(android.content.Intent(this, SplitScreenActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnWindowLayout)?.setOnClickListener {
            startActivity(android.content.Intent(this, WindowLayoutActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnResponsiveLayout)?.setOnClickListener {
            startActivity(android.content.Intent(this, ResponsiveLayoutActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnFloatingWindow)?.setOnClickListener {
            startActivity(android.content.Intent(this, FloatingWindowActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnFoldScreenCase)?.setOnClickListener {
            startActivity(android.content.Intent(this, FoldScreenCaseActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnMultiWindowCase)?.setOnClickListener {
            startActivity(android.content.Intent(this, MultiWindowCaseActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnFreeFormCase)?.setOnClickListener {
            startActivity(android.content.Intent(this, FreeFormCaseActivity::class.java))
        }
    }
}