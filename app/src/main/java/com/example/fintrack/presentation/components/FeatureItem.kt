package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FeatureItem(
    icon: ImageVector,
    title: String,
    description: String
){
    Column(
        modifier = Modifier.width(280.dp)
    ) {
        Surface(
            modifier = Modifier.size(56.dp),
            shape = RoundedCornerShape(14.dp),
            color = Color(0xFFF7F7F7)
        ) {
            Box(
                contentAlignment = Alignment.Center
            ){
                Icon(

                    imageVector = icon,
                    contentDescription = null,
                    tint = Color(0xFF123B4A),
                    modifier = Modifier.size(24.dp)

                )
            }
        }
        Spacer(
            modifier = Modifier.height(26.dp)
        )
        Text(
            text = title,
            color = Color(0xFF123B4A),
            fontSize = 28.sp
        )
        Spacer(
            modifier = Modifier.height(18.dp)
        )
        Text(
            text = description,
            color = Color(0xFF607D8B),
            fontSize = 18.sp,
            lineHeight = 30.sp
        )

    }
}




