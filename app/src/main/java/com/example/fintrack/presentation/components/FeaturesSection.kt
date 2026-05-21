package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FeaturesSection() {
    val screenWidth = LocalConfiguration.current.screenWidthDp
    val horizontalPadding = when {
        screenWidth > 600 -> 40.dp
        screenWidth < 600 -> 16.dp
        else -> 24.dp
    }
    val features = remember {
        listOf(
            Triple(
                Icons.Default.TrendingUp,
                "Interest Calculator",
                "Enter rate and period - FinTrack instantly shows the total amount to collect."
            ),
            Triple(
                Icons.Default.Notifications,
                "Due Date Alerts",
                "Get notifications when repayment dates are approaching."
            ),
            Triple(
                Icons.Default.Security,
                "Private & Secure",
                "Your loan records stay private and secure."
            )
        )
    }
    Column {
        HorizontalDivider(
            color = Color(0xFFEAEAEA)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = horizontalPadding,
                    vertical = 48.dp
                ),
            verticalArrangement = Arrangement.spacedBy(42.dp)

        ) {
            features.forEach { feature ->
                FeatureItem(
                    icon = feature.first,
                    title = feature.second,
                    description = feature.third
                )
            }
        }

        HorizontalDivider(
            color = Color(0xFFEAEAEA)
        )
    }
}
