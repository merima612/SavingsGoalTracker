package com.example.savings.presentation.ui.screens.add_goal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.savings.presentation.theme.MobileLab1Theme
import com.example.savings.presentation.ui.components.GoalInputField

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


        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 9.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                GoalInputField(
                    value = title,
                    onValueChange = { title = it },
                    label = "What are you saving for?"
                )


                GoalInputField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = "How much do you need?",
                    isNumber = true
                )

                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {},
                    enabled = isInputValid,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Save Savings Goal")
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun AdGoalScreenPreview() {
    MobileLab1Theme() {
        AddGoalScreen()
    }
}