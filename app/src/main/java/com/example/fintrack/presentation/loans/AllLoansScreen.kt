package com.example.fintrack.presentation.loans

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.fintrack.presentation.components.LoanFilterTabs
import com.example.fintrack.presentation.components.LoanItemCard
import com.example.fintrack.presentation.components.LoanSearchBar

@Composable
fun AllLoansScreen(
    viewModel: LoansViewModel =
        hiltViewModel()
){
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F8F8))
            .padding(20.dp)
    ) {
        Text(
            text = "All Loans",
            style =
                MaterialTheme.typography.headlineMedium,
            color = Color(0xFF123B4A)
        )
        Spacer(
            modifier = Modifier.height(8.dp)
        )
        Text(
            text = "Manage and track your ledger.",
            color = Color(0xFF607D8B)
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )
        Button(
            onClick = {

            }
        ) {
            Text(
                text = "Add New loan"
            )
        }
        Spacer(
            modifier = Modifier.height(24.dp)
        )
        LoanFilterTabs(
            selectedTab = state.selectedTab,
            onTabSelected = viewModel::updateTab
        )
        Spacer(
            modifier = Modifier.height(18.dp)
        )
        LoanSearchBar(
            query = state.searchQuery,
            onQueryChange =
                viewModel::updateSearch
        )
        Spacer(
            modifier = Modifier.height(24.dp)
        )
        LazyColumn(
            verticalArrangement =
                Arrangement.spacedBy(18.dp)
        ){
            items(state.loans) { loan ->
                LoanItemCard(
                    loan = loan
                )
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewAllLoansScreen(){
    AllLoansScreen()
}