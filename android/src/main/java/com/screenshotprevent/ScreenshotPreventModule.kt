package com.screenshotprevent

import android.content.Context
import android.hardware.display.DisplayManager
import android.util.Log
import android.view.Display
import android.view.WindowManager
import com.facebook.react.bridge.*
import com.facebook.react.modules.core.DeviceEventManagerModule

class ScreenshotPreventModule(private val reactContext: ReactApplicationContext) :
    ReactContextBaseJavaModule(reactContext), DisplayManager.DisplayListener {

    private var displayManager: DisplayManager? = null

    override fun getName(): String {
        return "ScreenshotPrevent"
    }

    @ReactMethod
    fun enable() {
        currentActivity?.window?.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
        startMonitoring()
    }

    @ReactMethod
    fun disable() {
        currentActivity?.window?.clearFlags(
            WindowManager.LayoutParams.FLAG_SECURE
        )
        stopMonitoring()
    }

    private fun startMonitoring() {
        if (displayManager == null) {
            displayManager = reactContext.getSystemService(Context.DISPLAY_SERVICE) as DisplayManager
            displayManager?.registerDisplayListener(this, null)
        }
    }

    private fun stopMonitoring() {
        displayManager?.unregisterDisplayListener(this)
        displayManager = null
    }

    override fun onDisplayAdded(displayId: Int) {
        val display = displayManager?.getDisplay(displayId)
        if (display?.flags?.and(Display.FLAG_PRESENTATION) == 0) {
            Log.d("ScreenshotPrevent", "Possible screen recording detected")
            sendEvent("ScreenRecording", mapOf("status" to "started"))
        }
    }

    override fun onDisplayRemoved(displayId: Int) {
        Log.d("ScreenshotPrevent", "Screen recording stopped")
        sendEvent("ScreenRecording", mapOf("status" to "stopped"))
    }

    override fun onDisplayChanged(displayId: Int) {}

    private fun sendEvent(event: String, params: Map<String, Any>) {
        reactContext
            .getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter::class.java)
            .emit(event, Arguments.makeNativeMap(params))
    }
}