package com.example.fintrack.presentation.dashboard

import android.R.attr.icon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.fintrack.presentation.components.OverviewCard
import com.example.fintrack.presentation.components.StatsTile

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel =
        hiltViewModel()
){
    val state by viewModel.uiState.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F8F8))
    ){
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(20.dp)
        ){
            Text(
                text = "Overview",
                style =
                    MaterialTheme.typography.headlineMedium,
                color = Color(0xFF123B4A)
            )
            Spacer(
                modifier = Modifier.height(8.dp)
            )
            Text(
                text = "Your loan portfolio at a glance,",
                color = Color(0xFF607D8B)
            )
            Spacer(
                modifier = Modifier.height(28.dp)
            )
            OverviewCard(
                title = "Total Lent",

                amount =
                    "₹${state.totalLent.toInt()}",
                icon = Icons.Default.TrendingUp,
                iconBg = Color(0xFFF1F5F9),
                amountColor = Color(0xFF123B4A)
                )
            Spacer(
                modifier = Modifier.height(18.dp)
            )
            OverviewCard(
                title = "Expected Return",
                amount =
                    "₹${state.expectedReturn.toInt()}",

                icon = Icons.Default.AttachMoney,
                iconBg = Color(0xFFFFF7ED),
                amountColor = Color(0xFFD97706)
                )
            Spacer(
                modifier = Modifier.height(18.dp)
            )
            OverviewCard(
                title = "Total Collected",

                amount =
                    "₹${state.totalCollected.toInt()}",
                icon = Icons.Default.CheckCircle,
                iconBg = Color(0xFFF0FDF4),
                amountColor = Color(0xFF059669)
                )
            Spacer(
                modifier = Modifier.height(30.dp)
            )
            StatsTile(
                title = "Active Loans",
                value =
                    state.activeLoans.toString(),
                icon = Icons.Default.AccessTime,
                valueColor = Color(0xFFF123B4A)
                )
            Spacer(
                modifier = Modifier.height(14.dp)
            )
            StatsTile(
                title = "Collection",
                value =
                    state.collectedLoans.toString(),
                icon = Icons.Default.CheckCircle,
                valueColor = Color(0xFF059669)
            )
        }
        NavigationBar{
            NavigationRailItem(
                selected = true,
                onClick = {},
                icon = {
                    Icon(
                        Icons.Default.Dashboard,
                        null
                    )
                },

                label = {
                    Text("Dashboard")
                }
            )

            NavigationBarItem(
                selected = false,
                onClick = {},
                icon = {
                    Icon(
                        Icons.Default.List,
                        null
                    )
                },
                label = {
                    Text("All Loans")
                }
            )
            NavigationBarItem(
                selected = false,
                onClick = {},
                icon = {
                    Icon(
                        Icons.Default.AddCircleOutline,
                        null
                    )
                },
                label = {
                    Text("New Loan")
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDashboardScreen(){
    DashboardScreen()
}