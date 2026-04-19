package com.example.savings.presentation.ui.screens.add_goal

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavHostController
import androidx.compose.ui.unit.dp
import com.example.savings.presentation.ui.screens.add_goal.components.AddGoalCard
import com.example.savings.presentation.util.AuthValidators
import com.example.savings.presentation.theme.DarkOnyx
@Composable
fun AddGoalScreen(onBackClick: () -> Unit, onSaveSuccess: () -> Unit) {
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
        containerColor = DarkOnyx,
        topBar = {
            TopAppBar(
                title = { Text("Back", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AddGoalCard(
                title = title,
                onTitleChange = onTitleChange,
                amount = amount,
                onAmountChange = onAmountChange,
                amountError = amountError,
                isInputValid = isInputValid,
                onSaveClick = onSaveClick
            )
        }
    }
}