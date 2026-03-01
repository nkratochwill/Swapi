package org.swapi.core.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable
data class MovieCollection(
    @Serializable
    val count: Int,
    @Serializable
    val next: String?,
    @Serializable
    val previous: String?,
    @SerialName(value = "results")
    val results: Collection<Movie>
)
