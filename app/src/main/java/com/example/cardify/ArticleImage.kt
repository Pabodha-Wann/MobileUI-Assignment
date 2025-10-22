package com.example.cardify


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


@Composable
fun ArticleImage(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.cityimg),
        contentDescription = "image",

        modifier = modifier
            .fillMaxSize(),


        contentScale = ContentScale.Crop
    )
}