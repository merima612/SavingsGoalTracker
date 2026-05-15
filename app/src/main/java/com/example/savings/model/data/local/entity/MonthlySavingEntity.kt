package com.example.savings.model.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "monthly_savings")
data class MonthlySavingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val month: String,
    val amount: Double
)