package com.example.fintrack.presentation.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fintrack.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalConfiguration
import com.example.fintrack.R.drawable.ic_google


@Composable
fun SignUpScreen(
    onGoogleClick: () -> Unit = {},
    onContinueClick: (
            String,
            String
            ) -> Unit = { _, _ -> },
    onSignInClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
){
    var email by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }
    var passwordVisible by remember {
        mutableStateOf(false)
    }
    val screenWidth = LocalConfiguration.current.screenWidthDp
    val cardWidth = when {
        screenWidth < 300 -> 0.95f
        screenWidth < 600 -> 0.85f
        else -> 0.60f
    }
    val titleSize = when {
        screenWidth < 360 -> 26.sp
        screenWidth < 600 -> 32.sp
        else -> 38.dp
    }
    val subtitleSize = when {
        screenWidth < 360 -> 14.sp
        else -> 16.sp
    }

    Box(
        modifier = Modifier.
             fillMaxSize()
            .background(Color(0xFFF8F8F8))
            .padding(20.dp),
    ){
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color(0xFF123B4A)
            )
        }
        Card(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth(cardWidth)
                .widthIn(max = 500.dp)
                .heightIn(max = 760.dp)
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(28.dp)
                ),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ){
            Column(
                modifier = Modifier
                    .padding(
                        horizontal = 24.dp,
                        vertical = 28.dp)
                    .verticalScroll(
                        rememberScrollState()
                    ),
                horizontalAlignment =
                    Alignment.CenterHorizontally
            ){
                
                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                Surface(
                    modifier = Modifier.size(80.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = Color(0xFF123B4A)
                ) {
                    Box(contentAlignment = Alignment.Center){
                        Icon(
                            painter = painterResource(
                                id = R.drawable.ic_open_book
                            ),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(42.dp)
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(24.dp)
                )
                Text(
                    text = "Create your account",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF123B4A)
                )
                Spacer(
                    modifier = Modifier.height(8.dp)
                )
                Text(
                    text = "Start tracking your loans today",
                    color = Color.Gray,
                    fontSize = 16.sp
                )
                Spacer(
                    modifier = Modifier.height(32.dp)
                )

                OutlinedButton(
                    onClick = onGoogleClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(16.dp),

                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White
                    )
                ) 
                {
                    Icon(
                        painter = painterResource(
                            id = ic_google
                        ),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(
                        modifier = Modifier.width(12.dp)
                    )

                    Text(
                        text = "Continue with Google",
                        color = Color.Black,
                        fontSize = 18.sp
                    )
                }
                Spacer(
                    modifier = Modifier.height(28.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = " or ",
                        color = Color(0xFF607D8B)
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(
                    modifier = Modifier.height(28.dp)
                )

                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Email address",
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                        },
                        placeholder = {
                            Text(
                                "Enter your email address"
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true

                    )
                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )

                    Text(
                        text = "Password",
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                        },
                        placeholder = {
                            Text(
                                "Create a password"
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),

                        visualTransformation =
                            if (passwordVisible)
                                VisualTransformation.None
                        else
                                PasswordVisualTransformation(),

                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    passwordVisible =
                                        !passwordVisible
                                }
                            ) {
                                Icon(
                                    imageVector =
                                        if (passwordVisible)
                                    Icons.Default.Visibility
                                    else
                                    Icons.Default.VisibilityOff,
                                    contentDescription = null
                                )
                            }
                        }
                    )
                    Spacer(
                        modifier = Modifier.height(32.dp)
                    )
                    Button(
                        onClick = {
                            onContinueClick(
                                email,
                                password
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                Color(0xFF123B4A)
                        )
                    ) {
                        Text(
                            text = "Continue ▸",
                            fontSize = 18.sp
                        )
                    }
                    Spacer(
                        modifier = Modifier.height(32.dp)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = Color(0xFFF5F5F5),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(vertical = 18.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ){
                        Text(
                            text = "Already have an account?",
                            color = Color(0xFF607D8B),
                            fontSize = 16.sp
                        )

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )
                        TextButton(
                            onClick = onSignInClick,
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text(
                                text = "Sign in",
                                color = Color(0xFF123B4A),
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                    }
                } }

            }

        }

    }
}

@Preview(showBackground = true)
@Composable
fun SignUpPreview(){
    SignUpScreen()
}