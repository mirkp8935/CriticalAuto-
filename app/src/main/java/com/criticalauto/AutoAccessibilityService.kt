package com.criticalauto

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.graphics.PixelFormat
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.view.accessibility.AccessibilityEvent

class AutoAccessibilityService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var window: LinearLayout? = null
    private var running = false
    private var attackRunnable: Runnable? = null
    private var healRunnable: Runnable? = null
    private var moveRunnable: Runnable? = null
    private lateinit var wm: WindowManager

    override fun onServiceConnected() {
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
    }
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() { stopMacro() }

    override fun onStartCommandCompat(action: String?) {}

    override fun onStartCommand(intent: android.content.Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == "SHOW") showPanel()
        return android.app.Service.START_STICKY
    }

    private fun showPanel() {
        if (window != null) return
        val panel = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; setPadding(8,8,8,8); setBackgroundColor(0xDD222222.toInt()) }
        panel.addView(Button(this).apply { text = "START"; setOnClickListener { startMacro() } })
        panel.addView(Button(this).apply { text = "STOP"; setOnClickListener { stopMacro() } })
        val params = WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT).apply { gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL; y = 100 }
        wm.addView(panel, params)
        window = panel
    }

    private fun startMacro() {
        if (running) return
        running = true
        // Placeholder coordinates are intentionally disabled until calibrated on the user's display.
    }
    private fun stopMacro() {
        running = false
        attackRunnable?.let(handler::removeCallbacks)
        healRunnable?.let(handler::removeCallbacks)
        moveRunnable?.let(handler::removeCallbacks)
    }
    @Suppress("unused")
    private fun tap(x: Float, y: Float, duration: Long = 70L) {
        val path = Path().apply { moveTo(x, y) }
        val gesture = GestureDescription.Builder().addStroke(GestureDescription.StrokeDescription(path, 0, duration)).build()
        dispatchGesture(gesture, null, null)
    }
    override fun onDestroy() {
        stopMacro()
        window?.let { wm.removeView(it) }
        window = null
        super.onDestroy()
    }
}
