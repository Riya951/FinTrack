package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun LoanFilterTabs(
    selectedTab: String,
    onTabSelected: (String) -> Unit
){
    val tabs =
        listOf(
            "All",
            "Active",
            "Overdue",
            "Collected"
        )
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {
        tabs.forEach { tab ->
            FilterChip(
                selected = selectedTab == tab,
                onClick = {
                    onTabSelected(tab)
                },
                label = {
                    Text(tab)
                }
            )
        }
    }
}