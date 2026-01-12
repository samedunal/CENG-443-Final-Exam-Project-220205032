package com.example.ceng443_final.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "participants")
data class ParticipantEntity(

    @PrimaryKey
    val userId: Int,

    val fullName: String,

    val title: String,

    val type: Int,   // 1 = Full, 2 = Student, 3 = None

    val photoPath: String
)
