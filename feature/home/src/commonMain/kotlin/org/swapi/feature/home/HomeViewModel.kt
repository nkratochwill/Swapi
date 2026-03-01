package org.swapi.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import org.swapi.feature.home.uistate.HomeScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.swapi.core.network.Resource
import org.swapi.core.network.SwapiRepository

class HomeViewModel (
    private val swapiRepository: SwapiRepository
) : ViewModel() {

    private val _homeScreenUiStateFlow: MutableStateFlow<Resource<HomeScreenUiState>> =
        MutableStateFlow(Resource.Loading())
    val homeScreenUiStateFlow = _homeScreenUiStateFlow.asStateFlow()

    init {
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch {
            _homeScreenUiStateFlow.emit(Resource.Loading())
            try {
                val movieCollectionResponse = swapiRepository.getMovieCollection()
                val planetCollectionResponse = swapiRepository.getPlanetCollection()
                _homeScreenUiStateFlow.emit(
                    Resource.Success(
                        HomeScreenUiState(
                            movieCollection = movieCollectionResponse,
                            planetCollection = planetCollectionResponse
                        )
                    )
                )

            } catch (exception: Exception) {
                _homeScreenUiStateFlow.emit(Resource.Error(exception.message.toString()))
            }
        }
    }
}
