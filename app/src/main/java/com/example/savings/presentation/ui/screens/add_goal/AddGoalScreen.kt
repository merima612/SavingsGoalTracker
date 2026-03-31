package com.example.savings.presentation.ui.screens.add_goal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.savings.presentation.theme.MobileLab1Theme
import com.example.savings.presentation.ui.components.GoalFormCard

@Composable
fun AddGoalScreen() {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    val isInputValid = title.isNotBlank() && (amount.toDoubleOrNull() ?: 0.0) > 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Create New Goal",
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp),
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        GoalFormCard(
            title = title,
            onTitleChange = { title = it },
            amount = amount,
            onAmountChange = { amount = it },
            onSaveClick = { /* logika za snimanje */ },
            isInputValid = isInputValid
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AddGoalScreenPreview() {
    MobileLab1Theme {
        AddGoalScreen()
    }
}