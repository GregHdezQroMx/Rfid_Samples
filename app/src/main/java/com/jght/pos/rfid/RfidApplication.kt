package com.jght.pos.rfid

import android.app.Application
import com.jght.pos.rfid.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class RfidApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            // Log Koin activity
            androidLogger()
            // Declare Android context
            androidContext(this@RfidApplication)
            // Declare modules
            modules(appModule)
        }
    }
}
