package com.example.savings.model.data.remote.api

import com.example.savings.model.data.remote.dto.SavingsTipDto
import retrofit2.http.*

interface SavingsApi {

    @GET("savings-tips")
    suspend fun getAllTips(): List<SavingsTipDto>

    @GET("savings-tips/{id}")
    suspend fun getTipById(@Path("id") id: Int): SavingsTipDto

    @POST("savings-tips")
    suspend fun createTip(@Body tip: SavingsTipDto): SavingsTipDto

    @PUT("savings-tips/{id}")
    suspend fun updateTip(@Path("id") id: Int, @Body tip: SavingsTipDto): SavingsTipDto

    @DELETE("savings-tips/{id}")
    suspend fun deleteTip(@Path("id") id: Int): retrofit2.Response<Unit>
}