package com.example.savings.presentation.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.savings.R
import com.example.savings.model.HardcodedData
import com.example.savings.presentation.theme.*
import com.example.savings.presentation.ui.components.UserInfoField
import com.example.savings.presentation.ui.screens.profile.util.Transaction

@Composable
fun ProfileScreen(navController: NavHostController) {
    ProfileContent(
        userName = HardcodedData.currentUserName,
        occupation = HardcodedData.currentUserOccupation,
        currency = HardcodedData.currentUserCurrency,
        transactions = HardcodedData.transactions,
        onLogoutClick = {
            // navController.navigate("login_screen")
        }
    )
}

@Composable
private fun ProfileContent(
    userName: String,
    occupation: String,
    currency: String,
    transactions: List<Transaction>,
    onLogoutClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkOnyx)
            .padding(dimensionResource(R.dimen.padding_large)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Profile Image Circle
            Surface(
                modifier = Modifier.size(100.dp),
                shape = CircleShape,
                color = TealPrimary
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = userName.take(2).uppercase(),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "User Profile",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = LightSurface),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    UserInfoField("Name", userName, Icons.Default.Person)
                    HorizontalDivider(color = Color.Black.copy(alpha = 0.1f))

                    UserInfoField("Occupation", occupation, Icons.Default.Build)
                    HorizontalDivider(color = Color.Black.copy(alpha = 0.1f))

                    UserInfoField("Currency", currency, Icons.Default.Star)
                }
            }
        }

        item {
            Text(
                text = "Recent Activity",
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        if (transactions.isEmpty()) {
            item {
                Text("No activity yet.", color = Color.Gray)
            }
        } else {
            items(transactions) { transaction ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = LightSurface.copy(alpha = 0.9f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Saved: ${transaction.amount} $", color = LightTextPrimary)
                        Text(transaction.date, color = LightTextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onLogoutClick,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
            ) {
                Text("Logout", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}