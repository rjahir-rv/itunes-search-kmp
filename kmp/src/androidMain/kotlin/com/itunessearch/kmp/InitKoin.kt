package com.itunessearch.kmp

import android.app.Application
import com.itunessearch.kmp.di.sharedModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

fun initKoin(application: Application) = startKoin {
    androidContext(application)
    modules(
        sharedModule
    )

}