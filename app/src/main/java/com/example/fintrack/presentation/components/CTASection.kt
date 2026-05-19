package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
    fun CTASection(
        onGetStartedClick: () -> Unit

    ){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 90.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Ready to take back control?",
            color = Color(0xFF123B4A),
            fontSize = 44.sp,
            fontWeight = FontWeight.Bold

        )
        Spacer(modifier = Modifier.height(20.dp)
        )
        Text(
            text = "Create your free account in seconds.",
            color = Color(0xFF607D8B),
            fontSize = 20.sp
        )
        Spacer(
            modifier = Modifier.height(40.dp)
        )
        Button(
            onClick = onGetStartedClick,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF123B4A)
            )
        ) {
            Text(
                text = "Create Free Account"
            )
        }
    }

    }