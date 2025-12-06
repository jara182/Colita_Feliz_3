package com.example.colitafeliz.data.ds

import android.content.Context
import com.example.colitafeliz.model.Dog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class DogStore(private val context: Context) {

    private val dogsFile = File(context.filesDir, "dogs.json")
    private val json = Json { prettyPrint = true; ignoreUnknownKeys = true }

    suspend fun readDogs(): List<Dog> {
        return withContext(Dispatchers.IO) {
            if (dogsFile.exists()) {
                val raw = dogsFile.readText()
                if (raw.isNotBlank()) {
                    try {
                        json.decodeFromString<List<Dog>>(raw)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        emptyList()
                    }
                } else {
                    emptyList()
                }
            } else {
                emptyList()
            }
        }
    }

    suspend fun saveAll(dogs: List<Dog>) {
        withContext(Dispatchers.IO) {
            val jsonString = json.encodeToString(dogs)
            dogsFile.writeText(jsonString)
        }
    }
}