package com.itunessearch.kmp.di

import com.itunessearch.kmp.network.ItunesApi
import com.itunessearch.kmp.network.NetworkClient
import com.itunessearch.kmp.repository.ItunesRepository
import com.itunessearch.kmp.useCase.GetItunes
import com.itunessearch.kmp.viewmodel.MainViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val sharedModule = module {
    single { NetworkClient().httpClient }
    single { ItunesApi(get()) }


    singleOf(::ItunesRepository)
    singleOf(::GetItunes)
    viewModelOf(::MainViewModel)
}