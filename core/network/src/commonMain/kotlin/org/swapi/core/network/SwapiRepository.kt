package org.swapi.core.network


class SwapiRepository(private val swapiApi: SwapiApi) {
    suspend fun getMovieCollection() = swapiApi.getMovieCollection()
    suspend fun getPlanetCollection() = swapiApi.getPlanetCollection()
}
