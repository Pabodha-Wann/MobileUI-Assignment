package com.example.cardify

import androidx.compose.foundation.background
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ArticleScreen(){
    Scaffold(
        bottomBar = { BottomNavBar()}
    ) { paddingValues->
        Box(
            modifier=Modifier
                .fillMaxSize()

                .padding(paddingValues)
        ){
            ArticleImage(
                modifier= Modifier.fillMaxWidth()
            )


            ArticleOverlay(
                modifier = Modifier.fillMaxWidth().align(Alignment.BottomStart)

            )

            TopIndicator(
                modifier = Modifier.align(Alignment.TopCenter).padding(10.dp)
            )

        }
    }

}
