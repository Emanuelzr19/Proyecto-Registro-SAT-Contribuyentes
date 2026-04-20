package com.manez.elsat2

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.manez.elsat2.cache.DatabaseDriverFactory
import com.manez.elsat2.cache.DatabaseInitializer
import com.manez.elsat2.cache.SATDatabase
import com.manez.elsat2.cache.di.appModule
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.dsl.module

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        enableEdgeToEdge()
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            App()
//        }
//    }
//}
//
//@Preview
//@Composable
//fun AppAndroidPreview() {
//    App()
//}
class SATApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val driverFactory = DatabaseDriverFactory(this)
        startKoin {
            androidContext(this@SATApplication)
            modules(
                module { single { driverFactory } },
                appModule
            )
        }
        CoroutineScope(Dispatchers.IO).launch {
            DatabaseInitializer.seed(SATDatabase(driverFactory.createDriver()))
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { App() }
    }
}
