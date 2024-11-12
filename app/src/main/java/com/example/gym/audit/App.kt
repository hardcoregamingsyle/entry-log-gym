package com.example.gym.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("entry-log-gym", "engine ready=$ok ($message)") }
    }
}
