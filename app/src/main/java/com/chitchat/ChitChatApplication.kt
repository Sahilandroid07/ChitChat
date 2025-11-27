package com.chitchat

import android.app.Application
import com.onesignal.OneSignal
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class ChitChatApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        OneSignal.initWithContext(this, "YOUR-ONESIGNAL-APP-ID")
    }
}