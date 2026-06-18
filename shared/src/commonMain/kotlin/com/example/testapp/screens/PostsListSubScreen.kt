package com.example.testapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun PostsListSubScreen(
    onClick : (String) -> Unit = {},
    postItems: List<Int>,
    modifier : Modifier = Modifier) {


    LazyColumn(modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)){

        items(postItems){ item ->

            Card(modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .clickable{
                    onClick("Post $item")
                },
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)) {

                Text("This is post number $item",
                    modifier = Modifier.padding(24.dp))
            }
        }

    }
}