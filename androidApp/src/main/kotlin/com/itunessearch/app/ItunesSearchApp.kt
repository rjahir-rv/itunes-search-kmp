package com.itunessearch.app

import android.app.Application
import com.itunessearch.kmp.initKoin

class ItunesSearchApp: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin(this@ItunesSearchApp)
    }
}