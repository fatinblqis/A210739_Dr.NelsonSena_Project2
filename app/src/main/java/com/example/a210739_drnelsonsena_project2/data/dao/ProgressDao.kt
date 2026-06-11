package com.example.a210739_drnelsonsena_project2.data.dao

import androidx.room.*
import com.example.a210739_drnelsonsena_project2.data.model.LearningProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {

    @Insert
    suspend fun insertProgress(progress: LearningProgress)

    @Update
    suspend fun updateProgress(progress: LearningProgress)

    @Delete
    suspend fun deleteProgress(progress: LearningProgress)

    @Query("SELECT * FROM learning_progress")
    fun getAllProgress(): Flow<List<LearningProgress>>

    @Query("SELECT * FROM learning_progress WHERE userId = :userId")
    fun getProgressByUser(userId: Int): Flow<List<LearningProgress>>

}