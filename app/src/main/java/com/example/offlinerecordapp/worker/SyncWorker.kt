package com.example.offlinerecords.worker

import android.content.Context
import android.util.Log
import androidx.room.Room
import androidx.work.*
import com.example.offlinerecords.data.local.AppDatabase
import com.example.offlinerecords.data.repository.RecordRepository
import com.google.firebase.Firebase
import com.google.firebase.crashlytics.crashlytics

class SyncWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        Log.d("sync_status", "SyncWorker started")

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "records_db"
        ).build()

        val repository = RecordRepository(
            db.recordDao(),
            applicationContext
        )

        return try {
            repository.syncRecords()
            Result.success()
        } catch (e: Exception) {
//            Log.e("Sync_error", "Sync failed ${e.message}")
            Firebase.crashlytics.recordException(e)
            Firebase.crashlytics.log("Sync failed ${e}")
            Result.retry()
        }
    }
}
