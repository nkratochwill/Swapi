package org.swapi.core.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PlanetCollection(
    val count: Int,
    val next: String?,
    val previous: String?,
    @SerialName("results") val results: List<Planet>
)
