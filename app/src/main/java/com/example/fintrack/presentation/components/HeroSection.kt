package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun HeroSection(
    onGetStartedClick: () -> Unit,

    onSignInClick: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 24.dp,
                vertical = 90.dp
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
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold

            )
        }
        Spacer(
            modifier = Modifier.height(34.dp)
        )
        Text(
            text = "Know exactly who owes\nyou - and how much.",
            color = Color(0xFF123B4A),
            fontSize = 54.sp,
            lineHeight = 66.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(
            modifier = Modifier.height(28.dp)
        )
        Text(
            text =
                "FinTrack is your personal ledger for money you lend. " +
                        "Track every rupee, interest, and due date - " +
                        "so nothing slips through the cracks.",
            color = Color(0xFF607D88),
            fontSize = 22.sp,
            lineHeight = 34.sp,
            textAlign = TextAlign.Center
        )
        Spacer(
            modifier = Modifier.height(42.dp)
        )
        Row {
            Button(
                onClick = onGetStartedClick,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF123B4A)
                )
            ) {
                Text(
                    text = "Start Tracking for Free"
                )
            }
            Spacer(
                modifier = Modifier.width(18.dp)
                )
                OutlinedButton(
                    onClick = onSignInClick
                ){
                    Text(
                        text = "Sign In"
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
