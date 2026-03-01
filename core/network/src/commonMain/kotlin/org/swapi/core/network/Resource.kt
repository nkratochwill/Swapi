package org.swapi.core.network

sealed class Resource<T>(
    open val data: T? = null,
    open val error: String? = null
) {
    data class Success<T>(override val data: T) : Resource<T>(data = data)
    class Loading<T> : Resource<T>()
    data class Error<T>(override val error: String) : Resource<T>(error = error)
}