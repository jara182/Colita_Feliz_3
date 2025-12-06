package com.example.colitafeliz.repository

import android.content.Context
import com.example.colitafeliz.data.ds.DogStore
import com.example.colitafeliz.model.Dog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class DogRepository private constructor(context: Context) {
    private val store = DogStore(context)

    // Hold the list of dogs in memory, exposed as a StateFlow
    private val _dogs = MutableStateFlow<List<Dog>>(emptyList())
    val dogsFlow: Flow<List<Dog>> = _dogs.asStateFlow()

    // Load initial data from the store
    suspend fun loadInitialData() {
        _dogs.value = store.readDogs()
    }

    fun getDogs(): List<Dog> = _dogs.value

    fun getDogById(id: String): Dog? = _dogs.value.find { it.id == id }

    suspend fun addDog(name: String, breed: String, age: Int, owner: String, avatarUrl: String?): Dog {
        val dog = Dog(UUID.randomUUID().toString(), name, breed, age, owner, avatarUrl)
        val updatedList = _dogs.value + dog
        _dogs.value = updatedList
        store.saveAll(updatedList)
        return dog
    }

    suspend fun deleteDog(id: String): Boolean {
        val current = _dogs.value
        val updated = current.filterNot { it.id == id }
        val changed = updated.size != current.size
        if (changed) {
            _dogs.value = updated
            store.saveAll(updated)
        }
        return changed
    }

    companion object {
        @Volatile private var instance: DogRepository? = null
        fun get(context: Context): DogRepository =
            instance ?: synchronized(this) {
                instance ?: DogRepository(context.applicationContext).also { instance = it }
            }
    }
}
