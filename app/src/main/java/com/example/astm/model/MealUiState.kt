package com.seupacote.app.ui

import com.example.astm.model.Meal

data class MealUiState(
    val isLoading: Boolean = true,
    val meals: List<Meal> = emptyList(),
    val errorMessage: String? = null
)