package org.swapi.feature.home.di

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import org.swapi.feature.home.HomeViewModel

val homeModule = module {
    viewModel { HomeViewModel(get()) }
}
