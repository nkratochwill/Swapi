package org.swapi.core.network

import httpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import org.swapi.core.model.MovieCollection
import org.swapi.core.model.PlanetCollection

class SwapiApi {

    suspend fun getMovieCollection(): MovieCollection {
        return httpClient.get("films").body<MovieCollection>()
    }

    suspend fun getPlanetCollection(): PlanetCollection {
        return httpClient.get("planets").body<PlanetCollection>()
    }
}
