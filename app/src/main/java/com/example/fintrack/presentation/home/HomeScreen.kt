package com.example.fintrack.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.fintrack.presentation.components.CTASection
import com.example.fintrack.presentation.components.FeatureItem
import com.example.fintrack.presentation.components.FeaturesSection
import com.example.fintrack.presentation.components.FooterSection
import com.example.fintrack.presentation.components.HeroSection
import com.example.fintrack.presentation.components.HomeHeader

@Composable
fun HomeScreen(
    onGetStartedClick: () -> Unit = {},
    onSignInClick: () -> Unit = {}
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        HomeHeader(
            onSignInClick = onSignInClick,
            onGetStartedClick = onGetStartedClick
        )
        HorizontalDivider(
            color = Color(0xFFEAEAEA)
        )
        HeroSection(
            onGetStartedClick = onGetStartedClick,
            onSignInClick = onSignInClick
        )

        FeaturesSection()
        CTASection(
            onGetStartedClick = onGetStartedClick
        )
        FooterSection()
    }
}