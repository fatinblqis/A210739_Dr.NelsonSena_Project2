package com.example.a210739_drnelsonsena_project2.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "learning_progress")
data class LearningProgress(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userId: Int,
    val topicName: String,
    val progressPercent: Int,

    val isFavorite: Boolean = false
)