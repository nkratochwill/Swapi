package org.swapi.core.network.di

import org.koin.dsl.module
import org.swapi.core.network.SwapiApi
import org.swapi.core.network.SwapiRepository

val networkModule = module {
    single { SwapiApi() }
    single { SwapiRepository(get()) }
}
