package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
    fun CTASection(
        onGetStartedClick: () -> Unit

    ){
        val configuration = LocalConfiguration.current
        val screenWidth = configuration.screenWidthDp

    val headingSize = when {
            screenWidth < 360 -> 30.sp
            screenWidth < 600 -> 38.sp
            else -> 48.sp
        }
        val subTextSize = when {
        screenWidth < 360 -> 14.sp
        screenWidth < 600 -> 18.sp
        else -> 22.sp

    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 72.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Ready to take back\ncontrol?",
            color = Color(0xFF123B4A),
            fontSize = headingSize,
            lineHeight = headingSize.value.times(1.1).sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()

        )
        Spacer(modifier = Modifier.height(20.dp)
        )
        Text(
            text = "Create your free account in seconds.",
            color = Color(0xFF607D8B),
            fontSize = subTextSize,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(0.9f)
        )
        Spacer(
            modifier = Modifier.height(36.dp)
        )
        Button(
            onClick = onGetStartedClick,
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .height(56.dp)
                .widthIn(max = 320.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF123B4A)
            )
        ) {
            Text(
                text = "Create Free Account",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }
    }

    }