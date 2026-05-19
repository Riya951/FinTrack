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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FeaturesSection(){
    Column {
        HorizontalDivider(
            color = Color(0xFFEAEAEA)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 24.dp,
                    vertical = 48.dp
                ),
            verticalArrangement = Arrangement.spacedBy(42.dp)

        ) {
            FeatureItem(
                icon = Icons.Default.TrendingUp,
                title = "Interest Calculator",
                description = "Enter rate and period - FinTrack instantly shows the total amount to collect."
            )
            FeatureItem(
                icon = Icons.Default.Notifications,
                title = "Due Date Alerts",
                description = "Get notification when repayment dates are approaching."
            )
            FeatureItem(
                icon = Icons.Default.Security,
                title = "Private & Secure",
                description =
                    "Your loan records stay private and secure."
            )
        }

        HorizontalDivider(
            color = Color(0xFFEAEAEA)
        )

    }
}

@Preview(showBackground = true)
@Composable
fun FeaturesSectionPreview(){
    FeaturesSection()
}
