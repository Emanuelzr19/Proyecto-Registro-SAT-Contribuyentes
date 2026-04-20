package com.manez.elsat2.cache.di

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import org.koin.core.component.KoinComponent
import org.koin.core.component.get

object KoinViewModelHelper : KoinComponent

@Composable
inline fun <reified T : Any> rememberKoinViewModel(): T {
    return remember { com.manez.elsat2.cache.di.KoinViewModelHelper.get<T>() }
}
