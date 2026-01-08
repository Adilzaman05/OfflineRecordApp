package com.example.offlinerecords.ui

import android.app.Application
import androidx.lifecycle.*
import androidx.room.Room
import com.example.offlinerecords.data.local.*
import com.example.offlinerecords.data.repository.RecordRepository
import kotlinx.coroutines.launch



class RecordViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)

    private val repository = RecordRepository(
        db.recordDao(),
        application.applicationContext
    )

    val records = repository.allRecords.asLiveData()

    fun addRecord(title: String, body: String) {
        viewModelScope.launch {
            repository.addRecord(
                RecordEntity(
                    title = title,
                    body = body,
                    timestamp = System.currentTimeMillis(),
                    isSynced = false
                )
            )
        }
    }

    fun syncWhenInternetBack() {
        viewModelScope.launch {
            repository.syncRecords()
        }
    }
}

