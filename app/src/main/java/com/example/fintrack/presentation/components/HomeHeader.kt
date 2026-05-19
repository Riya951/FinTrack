package com.example.fintrack.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fintrack.R

@Composable
fun HomeHeader(
    onSignInClick: () -> Unit = {},
    onGetStartedClick: () -> Unit = {}

){
    val screenWith =
        LocalConfiguration.current.screenWidthDp

    val compactMode =
        screenWith < 360
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(
                horizontal = 16.dp,
                vertical = 14.dp

            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(
                    id = R.drawable.ic_book_open
                ),
                contentDescription = null,
                tint = Color(0xFF123B4A),
                modifier = Modifier.size(
                    if (compactMode) 24.dp
                    else 28.dp
                )
            )
            Spacer(
                modifier = Modifier.width(8.dp)
            )
            Text(
                text = "FinTrack",
                color = Color(0xFF123B4A),
                fontSize =
                    if (compactMode) 18.sp
                else 20.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis

            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically

        ) {
            TextButton(
                onClick = onSignInClick,
                contentPadding = PaddingValues(
                    horizontal = 6.dp
                )
            ) {
                Text(
                    text = "Sign In",
                    color = Color(0xFF123B4A),
                    fontSize = if (compactMode) 13.sp
                    else 15.sp
                )
            }
            Spacer(
                modifier = Modifier.width(6.dp)
            )
            Button(
                onClick = onGetStartedClick,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF123B4A)
                ) ,
                contentPadding = PaddingValues(
                    horizontal = if (compactMode) 12.dp
                    else 18.dp,
                    vertical = 10.dp
                )
                ) {
                Text(
                    text = "Get Started",
                    fontSize = if (compactMode) 12.sp
                    else 14.sp,

                    maxLines = 1
                )
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun HomeHeaderPreview(){
    HomeHeader()
}