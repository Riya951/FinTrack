package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp

@Composable
fun FooterSection(){
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp

    val footerTextSize = when {
        screenWidth < 360 -> 12.sp
        screenWidth < 600 -> 14.sp
        else -> 16.sp
    }
    HorizontalDivider(
        color = Color(0xFFEAEAEA),
        thickness = 1.dp
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 20.dp),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = "FinTrack -Your personal lending ledger",
            color = Color(0xFF607D8B),
            fontSize = footerTextSize,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 500.dp)

        )
    }
}