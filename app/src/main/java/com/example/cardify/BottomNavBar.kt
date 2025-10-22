package com.example.cardify

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.filled.Article // And other icons you use
import androidx.compose.material.icons.filled.LocalActivity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BottomNavBar(modifier: Modifier = Modifier) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)

            .background(Color.Black),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ){
        NavItem(text="NEWS",icon=Icons.Default.Article)
        NavItem(text = "PROMOS", icon = Icons.Default.LocalActivity)
        NavItem(text = "SETTINGS", icon = Icons.Default.Settings)

    }
    
    
}

@Composable
fun NavItem(text:String,icon:ImageVector) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Icon(
            imageVector = icon,
            contentDescription = text,
            tint = Color.White.copy(alpha = 0.7f)

        )

        Text(
            text = text,
            fontSize = 10.sp,
            color= Color.White.copy(alpha = 0.7f)
        )
    }


}