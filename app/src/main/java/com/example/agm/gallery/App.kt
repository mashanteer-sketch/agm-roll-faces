package com.example.agm.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("agm-roll-faces", "engine ready=$ok ($message)") }
    }
}
