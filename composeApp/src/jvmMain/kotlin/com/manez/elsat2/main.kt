package com.manez.elsat2

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.manez.elsat2.cache.DatabaseDriverFactory
import com.manez.elsat2.cache.DatabaseInitializer
import com.manez.elsat2.cache.SATDatabase
import com.manez.elsat2.cache.di.appModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun main() = application {
    val driverFactory = DatabaseDriverFactory()

    startKoin {
        modules(
            module { single { driverFactory } },
            appModule
        )
    }

    val db = SATDatabase(driverFactory.createDriver())
    CoroutineScope(Dispatchers.IO).launch {
        DatabaseInitializer.seed(db)
    }

    Window(
        onCloseRequest = ::exitApplication,
        title = "Registro de Contribuyentes del SAT"
    ) {
        App()
    }
}