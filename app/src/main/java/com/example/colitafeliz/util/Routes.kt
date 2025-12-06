package com.example.colitafeliz.util

object Routes {
    const val Login = "login"
    const val Home = "home"
    const val RegisterDog = "register_dog"
    const val DogList = "dog_list"
    const val DogDetails = "dog_details/{dogId}"

    fun dogDetails(dogId: String): String {
        return "dog_details/$dogId"
    }
}