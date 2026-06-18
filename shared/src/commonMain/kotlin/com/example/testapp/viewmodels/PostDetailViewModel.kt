package com.example.testapp.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


class PostDetailViewModel(post : String) : ViewModel() {

    private val _post = MutableStateFlow(post)
    val post = _post.asStateFlow()

}