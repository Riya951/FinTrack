package com.example.fintrack.presentation.newloan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.fintrack.viewmodel.LoanViewModel

@Composable
fun NewLoanScreen(
    viewModel: NewLoanViewModel =
        hiltViewModel()
){
    val state by viewModel.uiState.collectAsState()
    val configuration
    = LocalConfiguration.current
    val screenWidth =
        configuration.screenWidthDp
    val isTablet =
        screenWidth > 600
    val horizontalPadding =
        if (isTablet) 48.dp else 20.dp
    val  formWidth =
        if (isTablet) 0.75f else 1f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F8F8))
            .verticalScroll(
                rememberScrollState()
            )
            .imePadding()
            .padding(
                horizontal = horizontalPadding,
                vertical = 20.dp
            ),
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(formWidth)
        ) { }
    }
}