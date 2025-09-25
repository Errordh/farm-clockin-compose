package com.example.farm.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("farm-clockin-compose", "engine ready=$ok ($message)") }
    }
}
