package com.example.testapp.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


@Serializable
sealed interface Route : NavKey{

    @Serializable
    data object Home : Route

    @Serializable
    data object Favorite : Route

    @Serializable
    data object Settings : Route

    @Serializable
    data class PostDetail(val post : String) : Route

}