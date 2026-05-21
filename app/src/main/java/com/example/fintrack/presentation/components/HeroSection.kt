package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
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
fun HeroSection(
    onGetStartedClick: () -> Unit,

    onSignInClick: () -> Unit
){
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp

    val compactMode = screenWidth < 360
    val tabletMode = screenWidth > 600

    val headingSize = when {
        compactMode -> 34.sp
        tabletMode  -> 60.sp
        else -> 48.sp
    }
    val descriptionSize = when {
        compactMode -> 16.sp
        tabletMode -> 20.sp
        else -> 20.sp
    }
    val headingLineHeight = when {
        compactMode -> 40.sp
        tabletMode -> 68.sp
        else -> 54.sp
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(
                horizontal = if (tabletMode) 40.dp else 20.dp,
                vertical = if (tabletMode) 96.dp else 72.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Surface(
            shape = RoundedCornerShape(50.dp),
            color = Color(0xFFFFF7ED)
        ){
            Text(
                text = "PERSONAL LENDING TRACKER",
                modifier = Modifier
                    .padding(
                        horizontal = 18.dp,
                        vertical = 8.dp
                    ),
                color = Color(0xFFD97706),
                fontSize = if (compactMode) 10.sp else 13.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1

            )
        }
        Spacer(
            modifier = Modifier.height(32.dp)
        )
        Text(
            text = "Know exactly who owes\nyou - and how much.",
            color = Color(0xFF123B4A),
            fontSize = headingSize,
            lineHeight = headingLineHeight,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            modifier = Modifier.widthIn(max = 900.dp)
        )
        Spacer(
            modifier = Modifier.height(24.dp)
        )
        Text(
            text =
                "FinTrack is your personal ledger for money you lend. " +
                        "Track every rupee, interest, and due date - " +
                        "so nothing slips through the cracks.",
            color = Color(0xFF607D88),
            fontSize = descriptionSize,
            lineHeight = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .widthIn(max = 700.dp)
        )
        Spacer(
            modifier = Modifier.height(40.dp)
        )
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ){
            Button(
                onClick = onGetStartedClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 320.dp)
                    .sizeIn(minHeight = 54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF123B4A)
                )
            ) {
                Text(
                    text = "Start Tracking for Free",
                    fontSize = 16.sp,
                    maxLines = 1
                )
            }

                OutlinedButton(
                    onClick = onSignInClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 320.dp)
                        .sizeIn(minHeight = 54.dp),
                    shape = RoundedCornerShape(14.dp)
                ){
                    Text(
                        text = "Sign In",
                        fontSize = 16.sp,
                        maxLines = 1
                    )
                }
            }
        }
     }
//@Preview(showBackground = true)
//@Composable
//fun HeroSectionPreview(){
//    HeroSection()
//
//}
