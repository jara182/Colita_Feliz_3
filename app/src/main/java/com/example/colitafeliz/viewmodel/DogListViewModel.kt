package com.example.colitafeliz.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.colitafeliz.model.Dog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class DogListUiState(val isLoading:Boolean=false, val dogs:List<Dog> = emptyList(), val error:String?=null)

class DogListViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = (app as com.example.colitafeliz.App).dogRepo

    private val _ui = MutableStateFlow(DogListUiState())
    val ui: StateFlow<DogListUiState> = _ui

    init {
        // Load the initial data from the file
        viewModelScope.launch {
            _ui.value = _ui.value.copy(isLoading = true)
            runCatching { repo.loadInitialData() }
                .onFailure { _ui.value = _ui.value.copy(isLoading = false, error = it.message) }
        }

        // Observe changes from the in-memory repository
        viewModelScope.launch {
            repo.dogsFlow.collect { list ->
                _ui.value = _ui.value.copy(isLoading = false, dogs = list, error = null)
            }
        }
    }

    // This function is now mostly for refreshing the UI from the repository's in-memory cache
    fun load() = viewModelScope.launch {
        _ui.value = _ui.value.copy(isLoading = true, error = null)
        // Simply update with the current state from the repo
        _ui.value = _ui.value.copy(isLoading = false, dogs = repo.getDogs())
    }

    fun delete(id: String) {
        viewModelScope.launch {
            runCatching { repo.deleteDog(id) }
                .onFailure { _ui.value = _ui.value.copy(error = it.message) }
        }
    }
}