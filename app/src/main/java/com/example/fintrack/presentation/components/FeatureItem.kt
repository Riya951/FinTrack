package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.work.Configuration

@Composable
fun FeatureItem(
    icon: ImageVector,
    title: String,
    description: String
){
    val screenWidth = LocalConfiguration.current.screenWidthDp
    val compactMode = screenWidth < 360
    val tabletMode = screenWidth > 600

    val titleSize = when {
        compactMode -> 24.sp
        tabletMode -> 36.sp
        else -> 30.sp
    }
    val descriptionSize = when {
        compactMode -> 14.sp
        tabletMode -> 20.sp
        else -> 17.sp
    }

    val lineHeight = remember(descriptionSize) {
        (descriptionSize.value * 1.6f).sp
    }
    val iconContainerSize = when {
        tabletMode -> 64.dp
        else -> 56.dp
    }
    val iconSize = when {
        tabletMode -> 32.dp
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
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
                    modifier = Modifier.size(28.dp)

                )
            }
        }
        Spacer(
            modifier = Modifier.height(24.dp)
        )
        Text(
            text = title,
            color = Color(0xFF123B4A),
            fontSize = titleSize,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        Spacer(
            modifier = Modifier.height(16.dp)
        )
        Text(
            text = description,
            color = Color(0xFF607D8B),
            fontSize = descriptionSize,
            lineHeight = descriptionSize.value.times(1.6).sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .widthIn(max = 420.dp)
        )
    }
}




