package com.example.savings.presentation.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
// Ovi importi popravljaju grešku na "Icon"
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Info
// Ovi importi popravljaju grešku na "colors" i "OutlinedTextFieldDefaults"
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.mobilelab1.R
import androidx.compose.material3.*

@Composable
fun GoalInputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isNumber: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),

        // leadingIcon sada radi jer smo uvezli Icons.Default
        leadingIcon = {
            if (isNumber) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = stringResource(R.string.amount_icon),
                    tint = MaterialTheme.colorScheme.primary // PROMIJENJENO: 'tint' umjesto 'color'
                )
            } else {
                Icon(
                    imageVector = Icons.Default.Create,
                    contentDescription = "Title Icon",
                    tint = MaterialTheme.colorScheme.primary // PROMIJENJENO: 'tint' umjesto 'color'
                )
            }
        },

        // colors sada radi jer koristimo OutlinedTextFieldDefaults
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            focusedLabelColor = MaterialTheme.colorScheme.primary
        ),

        keyboardOptions = if (isNumber) {
            KeyboardOptions(keyboardType = KeyboardType.Number)
        } else {
            KeyboardOptions.Default
        },
        singleLine = true
    )
}