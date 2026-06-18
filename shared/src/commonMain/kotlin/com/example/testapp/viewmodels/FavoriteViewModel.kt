package com.example.testapp.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


class FavoriteViewModel : ViewModel() {

    private val _posts = MutableStateFlow((1..20).toList())
    val posts = _posts.asStateFlow()

}