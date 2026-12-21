package com.criticalauto

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.accessibility.AccessibilityManager
import android.content.Context

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }
        layout.addView(TextView(this).apply {
            text = "Critical Auto — 초기 프로토타입\n\n접근성 서비스를 켜면 조작 테스트를 할 수 있습니다.\n현재 버전은 오브 인식·추적 기능이 포함되지 않은 입력 테스트용입니다."
            textSize = 17f
        })
        layout.addView(Button(this).apply {
            text = "다른 앱 위에 표시 허용"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            }
        })
        layout.addView(Button(this).apply {
            text = "접근성 서비스 설정 열기"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        layout.addView(Button(this).apply {
            text = "플로팅 조작창 실행"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    startService(Intent(this@MainActivity, AutoAccessibilityService::class.java).setAction("SHOW"))
                }
            }
        })
        setContentView(layout)
    }
}
