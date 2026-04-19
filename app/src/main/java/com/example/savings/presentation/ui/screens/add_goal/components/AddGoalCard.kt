package com.example.savings.presentation.ui.screens.add_goal.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.savings.presentation.theme.* // Imports your palette
import com.example.savings.presentation.ui.components.GoalInputField

@Composable
fun AddGoalCard(
    title: String,
    onTitleChange: (String) -> Unit,
    amount: String,
    onAmountChange: (String) -> Unit,
    amountError: String?,
    isInputValid: Boolean,
    onSaveClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = Color.White.copy(alpha = 0.1f)
            ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = LightSurface
        )
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Target Details",
                style = TextStyle(
                    color = LightTextPrimary,
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp
                )
            )

            GoalInputField(
                value = title,
                onValueChange = onTitleChange,
                label = "What are you saving for?"
            )

            GoalInputField(
                value = amount,
                onValueChange = onAmountChange,
                label = "Target Amount ($)",
                isNumber = true
            )

            if (amount.isNotBlank() && amountError != null) {
                Text(
                    text = amountError,
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onSaveClick,
                enabled = isInputValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TealPrimary,
                    contentColor = Color.White,
                    disabledContainerColor = TealPrimary.copy(alpha = 0.3f)
                )
            ) {
                Text(
                    text = "SAVE GOAL",
                    style = TextStyle(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp,
                        letterSpacing = 1.sp
                    )
                )
            }
        }
    }
}