package com.example.savings.model.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SavingsTipDto(
    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("content")
    val content: String,

    @SerializedName("category")
    val category: String
)