package com.example.presstogoback

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent


class BackService : AccessibilityService() {

    companion object {
        var instance: BackService? = null
            private set
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}

    override fun onInterrupt() {}

    override fun onUnbind(intent: android.content.Intent?): Boolean {
        instance = null
        return super.onUnbind(intent)
    }

    fun triggerBack() {
        performGlobalAction(GLOBAL_ACTION_BACK)
    }
}