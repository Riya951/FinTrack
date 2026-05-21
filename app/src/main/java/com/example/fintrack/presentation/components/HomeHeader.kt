package com.example.fintrack.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
    val configuration = LocalConfiguration.current

    val screenWidth = remember(configuration.screenWidthDp){
        configuration.screenWidthDp
    }

    val compactMode = screenWidth < 360
    val tabletMode = screenWidth > 600

    val horizontalPadding = when {
        tabletMode -> 40.dp
        compactMode -> 12.dp
        else -> 16.dp
    }

    val logoSize = when {
        compactMode -> 24.dp
        tabletMode -> 32.dp
        else -> 28.dp
    }
    val titleFontSize = when {
        compactMode -> 18.sp
        tabletMode -> 24.sp
        else -> 20.sp
    }
    val buttonFontSize = when {
        compactMode -> 12.sp
        tabletMode -> 16.sp
        else -> 14.sp
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .statusBarsPadding()
            .padding(
                horizontal = horizontalPadding,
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
                painter = painterResource(id = R.drawable.ic_open_book),
                contentDescription = "App Logo",
                tint = Color(0xFF123B4A),
                modifier = Modifier.size(logoSize)
            )
            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "FinTrack",
                color = Color(0xFF123B4A),
                fontSize = titleFontSize,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis

            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)

        ) {
            TextButton(
                onClick = onSignInClick,
                contentPadding = PaddingValues(
                    horizontal = if (compactMode) 4.dp else 8.dp
                )
            ) {
                Text(
                    text = "Sign In",
                    color = Color(0xFF123B4A),
                    fontSize = buttonFontSize,
                    maxLines = 1
                )
            }

            Button(
                onClick = onGetStartedClick,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF123B4A)),
                contentPadding = PaddingValues(
                    horizontal = when {
                        compactMode -> 10.dp
                        tabletMode -> 22.dp
                        else -> 18.dp
                   },
                    vertical = 10.dp
                ),
                modifier = Modifier
                    .widthIn(
                        min = 90.dp,
                        max = 180.dp
                    )
                ) {
                Text(
                    text = "Get Started",
                    fontSize = buttonFontSize,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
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
