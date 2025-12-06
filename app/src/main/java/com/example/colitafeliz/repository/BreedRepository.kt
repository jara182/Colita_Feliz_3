package com.example.colitafeliz.repository

import com.example.colitafeliz.data.remote.DogBreedApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class BreedRepository private constructor() {

    // Only show a controlled subset of breeds
    private val allowedBreeds = setOf(
        "labrador",
        "pug",
        "beagle",
        "chihuahua",
        "bulldog",
        "boxer",
        "poodle",
        "dalmatian",
        "rottweiler",
        "husky"
    )

    // Translations / nicer display names in Spanish
    private val breedTranslations = mapOf(
        "labrador" to "Labrador Retriever",
        "pug" to "Pug",
        "beagle" to "Beagle",
        "chihuahua" to "Chihuahua",
        "bulldog" to "Bulldog",
        "boxer" to "Boxer",
        "poodle" to "Poodle",
        "dalmatian" to "Dálmata",
        "rottweiler" to "Rottweiler",
        "husky" to "Husky Siberiano"
    )

    private fun translateBreed(english: String): String {
        val key = english.lowercase()
        return breedTranslations[key]
            ?: english.replaceFirstChar { it.uppercase() }
    }

    /**
     * Fetch breeds from the external API, filter to allowed ones and
     * return translated names, sorted alphabetically.
     */
    suspend fun fetchBreeds(): Result<List<String>> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = DogBreedApi.service.getAllBreeds()

            if (response.status != "success") {
                Result.failure(Exception("Error al obtener razas (${response.status})"))
            } else {
                val allBreeds = response.message.keys

                val filtered = allBreeds.filter { it.lowercase() in allowedBreeds }

                val translated = filtered
                    .map { translateBreed(it) }
                    .sorted()

                val finalList = if (translated.isNotEmpty()) {
                    translated
                } else {
                    allBreeds.map { translateBreed(it) }.sorted()
                }

                Result.success(finalList)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: BreedRepository? = null

        fun get(): BreedRepository =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: BreedRepository().also { INSTANCE = it }
            }
    }
}
