package com.example.savings.presentation.ui.screens.add_goal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.savings.R
import com.example.savings.presentation.ui.components.GoalInputField
import com.example.savings.presentation.util.AuthValidators

@Composable
fun AddGoalScreen(
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }

    val titleError = AuthValidators.validateGoalTitle(title)
    val amountError = AuthValidators.validateAmount(amount)
    val isInputValid = titleError == null && amountError == null && title.isNotBlank()

    AddGoalContent(
        title = title,
        onTitleChange = { title = it },
        amount = amount,
        onAmountChange = { amount = it },
        amountError = amountError,
        isInputValid = isInputValid,
        onBackClick = onBackClick,
        onSaveClick = onSaveSuccess
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddGoalContent(
    title: String,
    onTitleChange: (String) -> Unit,
    amount: String,
    onAmountChange: (String) -> Unit,
    amountError: String?,
    isInputValid: Boolean,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                .padding(dimensionResource(R.dimen.padding_large)),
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
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 9.dp)
            ) {
                Column(
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_large)),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    GoalInputField(
                        value = title,
                        onValueChange = onTitleChange,
                        label = "What are you saving for?"
                    )

                    GoalInputField(
                        value = amount,
                        onValueChange = onAmountChange,
                        label = "How much do you need?",
                        isNumber = true
                    )

                    if (amount.isNotBlank() && amountError != null) {
                        Text(
                            text = amountError,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = onSaveClick,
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
}