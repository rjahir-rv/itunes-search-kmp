package com.itunessearch.kmp.di

import org.koin.core.context.startKoin

fun initKoin(){
    startKoin {
        modules(sharedModule)
    }
}