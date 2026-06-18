package com.example.testapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.testapp.viewmodels.HomeViewModel


@Composable
fun HomeScreen (
    onClick : (String) -> Unit,
    viewModel : HomeViewModel = viewModel(),
    modifier : Modifier = Modifier){

    val posts by viewModel.posts.collectAsState()

    Column(modifier = modifier.fillMaxSize().padding(6.dp)){


        PostsListSubScreen(
            onClick = onClick,
            postItems = posts,
            modifier = Modifier.fillMaxSize())



    }


}