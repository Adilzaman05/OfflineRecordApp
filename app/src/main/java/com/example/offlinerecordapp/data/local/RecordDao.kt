package com.example.offlinerecords.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: RecordEntity): Long

    @Query("SELECT * FROM records ORDER BY timestamp DESC")
    fun getAll(): Flow<List<RecordEntity>>

    @Query("SELECT * FROM records WHERE isSynced = 0")
    suspend fun getUnsynced(): List<RecordEntity>

    @Query("UPDATE records SET isSynced = 1 WHERE id = :id")
    suspend fun markAsSynced(id: Int)
}