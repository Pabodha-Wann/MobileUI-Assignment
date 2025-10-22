package com.example.cardify
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
//import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun ArticleOverlay(modifier: Modifier = Modifier) {
    Column(

        modifier = modifier
            .background(

                Brush.verticalGradient(
                    colors = listOf(Color.Transparent, Color.Black),
                    startY = 0f,
                    endY = 1000f
                )
            )
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {

        Text(
            text = "TECH",
            color = Color(0xFFF9A825),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,

            modifier = Modifier


                .border(
                    width=1.dp,
                    color = Color(0xFFF9A825),
                    shape = RoundedCornerShape(10.dp)
                )

                .background(
                    color= Color(0xFFF9A825).copy(alpha = 0.2f),
                    shape = RoundedCornerShape(10.dp)
                )
                .padding(horizontal = 20.dp, vertical = 4.dp)

        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "The Future of Urban Living",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.width(32.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(Icons.Default.Person, contentDescription = "Author",tint = Color.White.copy(alpha = 0.7f))
            Spacer(Modifier.width(4.dp))
            Text("Sarah Chen", color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)

            Spacer(Modifier.width(16.dp))


            Icon(Icons.Default.Check, contentDescription = "Time", tint = Color.White.copy(alpha = 0.7f))
            Spacer(Modifier.width(4.dp))
            Text("8 min read", color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)


        }

    }
}