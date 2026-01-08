package com.example.offlinerecords.data.remote

import com.example.offlinerecords.data.local.RecordEntity
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("posts")
    suspend fun postRecord(
        @Body record: RecordEntity
    ): Response<Unit>
}