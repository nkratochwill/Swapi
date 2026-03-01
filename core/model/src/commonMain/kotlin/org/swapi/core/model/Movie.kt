package org.swapi.core.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable

data class Movie(
    @Serializable
    val characters: Collection<String>,
    @Serializable
    val created: String,
    @Serializable
    val director: String,
    @Serializable
    val edited: String,
    @SerialName(value = "episode_id")
    val episodeId: Int,
    @SerialName(value = "opening_crawl")
    val openingCrawl: String,
    @Serializable
    val planets: Collection<String>,
    @Serializable
    val producer: String,
    @SerialName(value = "release_date")
    val releaseDate: String,
    @Serializable
    val species: Collection<String>,
    @Serializable
    val starships: Collection<String>,
    @Serializable
    val title: String,
    @Serializable
    val url: String,
    @Serializable
    val vehicles: Collection<String>
)