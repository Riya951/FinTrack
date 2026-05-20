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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fintrack.R

@Composable
fun SignInScreen(
    onGoogleClick: () -> Unit = {},
    onContinueClick: (
            String,
            String
            ) -> Unit = { _, _ -> },

    onSignUpClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {
 var email by remember {
     mutableStateOf("")
 }
    var password by remember {
        mutableStateOf("")
    }
    var passwordVisible by remember {
        mutableStateOf(false)
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Color(0xFFF8F8F8)
            )
            .padding(20.dp),

        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 16.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color(0xFF123B4A)
            )
        }
        Card(
            modifier = Modifier.fillMaxWidth()
                .widthIn(max = 500.dp)
                .shadow(
                    elevation = 6.dp,
                    shape = RoundedCornerShape(28.dp)
                ),
            shape = RoundedCornerShape(28.dp),
            
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )

        ) {
            Column(
                modifier = Modifier.padding(
                    horizontal = 28.dp,
                    vertical = 32.dp
                )
                    .verticalScroll(
                        rememberScrollState()
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    modifier = Modifier.size(92.dp),
                    shape = RoundedCornerShape(28.dp),
                    color = Color(0xFF123B4A),
                    tonalElevation = 6.dp

                ) {
                    Box(
                        contentAlignment = Alignment.Center
                    ){
                        Icon(
                            painter = painterResource(
                                id = R.drawable.ic_book_open
                            ),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(48.dp)
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.height(32.dp)
                )
                Text(
                    text = "Welcome back",
                    color = Color(0xFF123B4A),
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold

                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )
                Text(
                    text = "Sign in to your LoanBook account",
                    color = Color(0xFF607D8B),
                    fontSize = 18.sp
                )

                Spacer(
                    modifier = Modifier.height(42.dp)
                )
                Box{
                    OutlinedButton(
                        onClick = onGoogleClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(62.dp),

                        shape = RoundedCornerShape(16.dp),

                        colors =
                            ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.White
                            )

                    ) {
                        Icon(
                            painter = painterResource(
                                id = R.drawable.ic_google
                            ),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier = Modifier.size(24.dp)

                        )
                        Spacer(
                            modifier = Modifier.width(14.dp)
                        )
                        Text(
                            text = "Continue with Google",
                            color = Color.Black,
                            fontSize = 20.sp

                        )
                    }
//                    Surface(
//                        modifier = Modifier
//                            .align(Alignment.TopEnd),
//                        shape = RoundedCornerShape(12.dp),
//                        color = Color(0xFFF5F5F5)
//                    )
//                    {
//                        Text(
//                            text = "Last used",
//                            modifier = Modifier.padding(
//                                horizontal = 12.dp,
//                                vertical = 6.dp
//                            ),
//                            color = Color(0xFF707D8B),
//
//                            fontSize = 14.sp
//                        )
//                    }
                }
                Spacer(
                    modifier = Modifier.height(34.dp)
                )
                Row(
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = " or ",
                        color = Color(0xFF607D8B),
                        fontSize = 18.sp
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(
                    modifier = Modifier.height(40.dp)
                )

                Column(
                    modifier = Modifier.fillMaxWidth()
                )
                {
                    Text(
                        text = "Email address",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )
                    OutlinedTextField(
                        value = email,

                        onValueChange = {
                            email = it
                        },
                        placeholder = {
                            Text(
                                text = "Enter your email address",
                                color = Color(0xFF607D8B)
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp)
                    )
                    Spacer(
                        modifier = Modifier.height(26.dp)
                    )
                    Text(
                        text = "Password",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                        },
                        placeholder = {
                            Text(
                                text = "Enter your password",
                                color = Color(0xFF607D8B)
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),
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
                                    contentDescription = null,
                                    tint = Color.LightGray

                                )
                            }
                        }
                    )
                    Spacer(
                        modifier = Modifier.height(34.dp)
                    )
                    Button(
                        onClick = {
                            onContinueClick(
                                email,
                                password
                            )

                        },
                        modifier = Modifier.fillMaxWidth()
                            .height(62.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                    Color(0xFF123B4A)
                            )
                    ){
                        Text(
                            text = "Continue ▸",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(
                        modifier = Modifier.height(42.dp)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = Color(0xFFF7F7F7),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .padding(vertical = 20.dp),
                        contentAlignment = Alignment.Center
                    ){
                        Row(
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Don't have and account?",
                                color = Color(0xFF607D8B),
                                fontSize = 18.sp
                            )
                            Spacer(
                                modifier = Modifier.width(6.dp)
                            )
                            TextButton(
                                onClick = onSignUpClick,
                                contentPadding =
                                    PaddingValues(0.dp)
                            ) {
                                Text(
                                    text = "Sign up",
                                    color = Color(0xFF123B4A),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignInPreview(){
    SignInScreen()
}