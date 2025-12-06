package com.example.colitafeliz.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.colitafeliz.App
import com.example.colitafeliz.repository.BreedRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RegisterDogUiState(
    val name: String = "",
    val ageYears: String = "",
    val owner: String = "",

    // Breeds coming from external API
    val breeds: List<String> = emptyList(),
    val selectedBreed: String? = null,
    val isBreedsLoading: Boolean = false,
    val breedsError: String? = null,

    // Photo
    val avatarUri: Uri? = null,

    // General state
    val isLoading: Boolean = false,
    val error: String? = null,
    val done: Boolean = false
)

class RegisterDogViewModel(app: Application) : AndroidViewModel(app) {

    private val dogRepo = (app as App).dogRepo
    private val breedRepo = BreedRepository.get()

    private val _ui = MutableStateFlow(RegisterDogUiState())
    val ui: StateFlow<RegisterDogUiState> = _ui

    init {
        loadBreeds()
    }

    fun onChange(
        name: String? = null,
        ageYears: String? = null,
        owner: String? = null,
        avatarUri: Uri? = null
    ) {
        _ui.update {
            it.copy(
                name = name ?: it.name,
                ageYears = ageYears ?: it.ageYears,
                owner = owner ?: it.owner,
                avatarUri = avatarUri ?: it.avatarUri,
                error = null
            )
        }
    }

    fun onBreedSelected(breed: String) {
        _ui.update { it.copy(selectedBreed = breed) }
    }

    fun loadBreeds() {
        viewModelScope.launch {
            _ui.update { it.copy(isBreedsLoading = true, breedsError = null) }

            val result = breedRepo.fetchBreeds()

            result
                .onSuccess { breeds ->
                    _ui.update {
                        it.copy(
                            isBreedsLoading = false,
                            breeds = breeds,
                            selectedBreed = breeds.firstOrNull()
                        )
                    }
                }
                .onFailure { e ->
                    _ui.update {
                        it.copy(
                            isBreedsLoading = false,
                            breedsError = e.message ?: "Error al cargar razas"
                        )
                    }
                }
        }
    }

    fun submit() {
        val state = _ui.value

        if (state.name.isBlank() ||
            state.owner.isBlank() ||
            state.ageYears.isBlank() ||
            state.selectedBreed.isNullOrBlank() ||
            state.avatarUri == null
        ) {
            _ui.update { it.copy(error = "Completa todos los campos y toma una foto.") }
            return
        }

        val age = state.ageYears.toIntOrNull()
        if (age == null || age < 0) {
            _ui.update { it.copy(error = "La edad debe ser un número válido.") }
            return
        }

        viewModelScope.launch {
            _ui.update { it.copy(isLoading = true, error = null) }

            try {
                dogRepo.addDog(
                    name = state.name,
                    breed = state.selectedBreed,
                    age = age,
                    owner = state.owner,
                    avatarUrl = state.avatarUri.toString()
                )

                _ui.update {
                    it.copy(
                        isLoading = false,
                        done = true,
                        name = "",
                        ageYears = "",
                        owner = "",
                        avatarUri = null
                    )
                }
            } catch (e: Exception) {
                _ui.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Error al guardar la mascota"
                    )
                }
            }
        }
    }

    fun acknowledgeDone() {
        _ui.update { it.copy(done = false) }
    }
}
