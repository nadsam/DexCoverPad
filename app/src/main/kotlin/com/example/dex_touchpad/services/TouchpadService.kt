package com.example.dex_touchpad.services

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import android.util.Log
import com.example.dex_touchpad.IMouseControl

private const val TAG = "TouchpadService"

class TouchpadService : Service() {

    private val localBinder = LocalBinder()
    var mouseControl: IMouseControl? = null
        private set

    inner class LocalBinder : Binder() {
        fun getService(): TouchpadService = this@TouchpadService
    }

    override fun onCreate() {
        super.onCreate()
        Log.d(TAG, "TouchpadService created")
    }

    override fun onBind(intent: Intent?): IBinder = localBinder

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "TouchpadService destroyed")
    }

    fun setMouseControl(service: IMouseControl?) {
        mouseControl = service
        Log.d(TAG, "MouseControl service ${if (service != null) "connected" else "disconnected"}")
    }
}
