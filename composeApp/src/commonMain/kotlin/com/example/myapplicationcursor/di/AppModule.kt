package com.example.myapplicationcursor.di

import com.example.myapplicationcursor.data.repository.AuthRepositoryImpl
import com.example.myapplicationcursor.domain.repository.AuthRepository
import com.example.myapplicationcursor.domain.usecase.LoginUseCase
import com.example.myapplicationcursor.presentation.login.LoginViewModel
import com.example.myapplicationcursor.presentation.main.MainViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModules = listOf(
    module {
        single<AuthRepository> { AuthRepositoryImpl() }
        factory { LoginUseCase(get()) }
        viewModel { LoginViewModel(get()) }
        viewModel { MainViewModel(get()) }
    }
)
