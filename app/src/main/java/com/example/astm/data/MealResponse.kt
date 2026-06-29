package com.seupacote.app.data

import com.example.astm.model.Meal
import com.google.gson.annotations.SerializedName


data class MealResponse(
    val meals: List<MealDto>?
)


data class MealDto(
    @SerializedName("idMeal") val idMeal: String,
    @SerializedName("strMeal") val strMeal: String,
    @SerializedName("strMealThumb") val strMealThumb: String
) {

    fun toMeal(): Meal {
        return Meal(
            id = idMeal,
            name = strMeal,
            imageUrl = strMealThumb
        )
    }
}