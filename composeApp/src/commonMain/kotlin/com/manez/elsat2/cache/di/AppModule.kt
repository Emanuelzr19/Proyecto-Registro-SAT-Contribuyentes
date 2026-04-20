package com.manez.elsat2.cache.di

import com.manez.elsat2.cache.ContribuyenteRepositoryImpl
import com.manez.elsat2.cache.DatabaseDriverFactory
import com.manez.elsat2.cache.DatabaseInitializer
import com.manez.elsat2.cache.EstadoRepositoryImpl
import com.manez.elsat2.cache.MunicipioRepositoryImpl
import com.manez.elsat2.cache.SATDatabase
import com.manez.elsat2.cache.repository.ContribuyenteRepository
import com.manez.elsat2.cache.repository.EstadoRepository
import com.manez.elsat2.cache.repository.MunicipioRepository
import com.manez.elsat2.viewmodel.ContribuyenteDetailViewModel
import com.manez.elsat2.viewmodel.ContribuyenteFormViewModel
import com.manez.elsat2.viewmodel.ContribuyenteListViewModel
import org.koin.dsl.module

val appModule = module {
    single { get<DatabaseDriverFactory>().createDriver() }
    single { SATDatabase(get()) }
    single { DatabaseInitializer }

    single<EstadoRepository> { EstadoRepositoryImpl(get()) }
    single<MunicipioRepository> { MunicipioRepositoryImpl(get()) }
    single<ContribuyenteRepository> { ContribuyenteRepositoryImpl(get()) }

    factory { ContribuyenteListViewModel(get()) }
    factory { ContribuyenteFormViewModel(get(), get(), get()) }
    factory { ContribuyenteDetailViewModel(get()) }
}