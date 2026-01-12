package com.example.ceng443_final.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.ceng443_final.data.entity.ParticipantEntity

@Dao
interface ParticipantDao {

    @Insert
    suspend fun insertParticipant(participant: ParticipantEntity)

    @Query("SELECT * FROM participants")
    suspend fun getAllParticipants(): List<ParticipantEntity>

    @Query("SELECT * FROM participants WHERE userId = :id LIMIT 1")
    suspend fun getParticipantById(id: Int): ParticipantEntity?
}
