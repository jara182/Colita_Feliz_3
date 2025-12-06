package com.example.colitafeliz.data.remote

import retrofit2.http.GET

// Response from Dog CEO API: https://dog.ceo/api/breeds/list/all
data class DogBreedResponse(
    val message: Map<String, List<String>>,
    val status: String
)

interface DogBreedApiService {
    @GET("breeds/list/all")
    suspend fun getAllBreeds(): DogBreedResponse
}
