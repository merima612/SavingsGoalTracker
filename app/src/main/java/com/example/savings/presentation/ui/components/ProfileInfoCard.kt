package com.example.savings.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ProfileInfoCard(
    userName: String,
    occupation: String,
    currency: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            UserInfoField(
                label = "Name",
                value = userName,
                icon = Icons.Default.Person
            )
            HorizontalDivider(color = Color(0xFFF0F0F0))

            UserInfoField(
                label = "Occupation",
                value = occupation,
                icon = Icons.Default.Build
            )
            HorizontalDivider(color = Color(0xFFF0F0F0))

            UserInfoField(
                label = "Currency",
                value = currency,
                icon = Icons.Default.Star
            )
        }
    }
}