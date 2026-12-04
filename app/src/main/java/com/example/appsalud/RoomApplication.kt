package com.example.appsalud

import android.app.Application
import android.util.Log
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class RoomApplication : Application()
{
    override fun onCreate()
    {
        val previo = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { hilo, error ->
            Log.e("ERROR_APP", "Fallo fatal:", error)
            previo?.uncaughtException(hilo, error)
        }
        super.onCreate()
    }
}
