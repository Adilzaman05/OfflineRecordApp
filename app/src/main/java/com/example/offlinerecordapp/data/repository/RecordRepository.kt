package com.example.offlinerecords.data.repository

import android.content.Context
import android.util.Log
import com.example.offlinerecords.data.local.RecordDao
import com.example.offlinerecords.data.local.RecordEntity
import com.example.offlinerecords.data.remote.RetrofitClient
import com.example.offlinerecords.utils.NetworkUtils
import com.google.firebase.Firebase
import com.google.firebase.crashlytics.crashlytics

class RecordRepository(
    private val dao: RecordDao,
    private val context: Context
) {

    val allRecords = dao.getAll()

    suspend fun addRecord(record: RecordEntity) {
        val id = dao.insert(record)
        val localId = id.toInt()

        if (NetworkUtils.isInternetAvailable(context)) {
            syncSingleRecord(record.copy(id = localId))
        }
    }

    suspend fun syncRecords() {
        dao.getUnsynced().forEach {
            syncSingleRecord(it)
        }
    }

    private suspend fun syncSingleRecord(record: RecordEntity) {
        try {
            val response = RetrofitClient.api.postRecord(record)
            if (response.isSuccessful) {
                dao.markAsSynced(record.id)
            }
        } catch (e: Exception) {
            Firebase.crashlytics.recordException(e)
            Firebase.crashlytics.log("Sync failed for record id=${record.id}")
        }
    }
}

