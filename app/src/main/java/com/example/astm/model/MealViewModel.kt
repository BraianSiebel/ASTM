package com.seupacote.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.astm.data.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {
    private val repository = MealRepository()

    private val _uiState = MutableStateFlow(MealUiState())
    val uiState: StateFlow<MealUiState> = _uiState.asStateFlow()

    init {
        getMeals()
    }

    private fun getMeals() {
        viewModelScope.launch {
            _uiState.value = MealUiState(isLoading = true)
            try {
                val result = repository.fetchMeals()
                _uiState.value = MealUiState(
                    isLoading = false,
                    meals = result
                )
            } catch (e: Exception) {
                _uiState.value = MealUiState(
                    isLoading = false,
                    errorMessage = "Erro ao carregar dados: ${e.localizedMessage}"
                )
            }
        }
    }
}