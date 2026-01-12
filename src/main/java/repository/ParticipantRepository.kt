package com.example.ceng443_final.repository

import android.content.Context
import com.example.ceng443_final.data.dao.ParticipantDao
import com.example.ceng443_final.data.database.AppDatabase
import com.example.ceng443_final.data.entity.ParticipantEntity

/**
 * Repository layer:
 * - ViewModel bu sınıfla konuşur
 * - UI (Activity) buraya ASLA direkt erişmez
 */
class ParticipantRepository private constructor(
    private val participantDao: ParticipantDao
) {

    suspend fun insertParticipant(participant: ParticipantEntity) {
        participantDao.insertParticipant(participant)
    }

    suspend fun getAllParticipants(): List<ParticipantEntity> {
        return participantDao.getAllParticipants()
    }

    suspend fun getParticipantById(id: Int): ParticipantEntity? {
        return participantDao.getParticipantById(id)
    }

    companion object {
        @Volatile
        private var INSTANCE: ParticipantRepository? = null

        fun getInstance(context: Context): ParticipantRepository {
            return INSTANCE ?: synchronized(this) {
                val database = AppDatabase.getDatabase(context.applicationContext)
                val instance = ParticipantRepository(database.participantDao())
                INSTANCE = instance
                instance
            }
        }
    }
}
