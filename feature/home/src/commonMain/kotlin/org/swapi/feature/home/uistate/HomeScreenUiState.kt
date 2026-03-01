package org.swapi.feature.home.uistate

import org.swapi.core.model.MovieCollection
import org.swapi.core.model.PlanetCollection

data class HomeScreenUiState(
    val movieCollection: MovieCollection,
    val planetCollection: PlanetCollection,
)
