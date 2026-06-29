package com.seupacote.app.data

import retrofit2.http.GET

interface MealApi {
    // Buscando uma lista padrão (ex: pratos com frango)
    @GET("filter.php?c=Chicken")
    suspend fun getMeals(): MealResponse
}