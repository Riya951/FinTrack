package com.example.fintrack.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fintrack.data.local.entity.LoanEntity

@Composable
fun LoanItemCard(
    loan: LoanEntity
){
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ){
        Column{
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {
                Column{
                    Text(
                        text = "Borrower",
                        color = Color(0xFF607D8B),
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )
                    Text(
                        text = loan.borrowerName,
                        fontSize = 20.sp
                    )
                }
                Column{
                    Text(
                        text = "Amount",
                        color = Color(0xFF607D8B),
                        fontWeight = FontWeight.SemiBold

                    )
                    Spacer(
                        modifier = Modifier.height(18.dp)
                    )
                    Text(
                        text = "₹${loan.amount.toInt()}",
                        fontSize = 20.sp
                    )
                }
            }
            HorizontalDivider()
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),

                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text =
                        "${loan.interestRate}%",
                    color = Color(0xFF607D8B)
                )
                Text(
                    text = loan.dueDate,
                    color = Color(0xFF607D8B)
                )
            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun PreviewLoanItemCard(){
//    LoanItemCard()
//}