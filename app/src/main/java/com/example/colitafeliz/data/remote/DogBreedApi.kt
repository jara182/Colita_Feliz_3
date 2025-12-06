package com.example.colitafeliz.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object DogBreedApi {

    private const val BASE_URL = "https://dog.ceo/api/"

    val service: DogBreedApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DogBreedApiService::class.java)
    }
}
