package com.example.a210739_drnelsonsena_project2.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.a210739_drnelsonsena_project2.data.model.User
import com.example.a210739_drnelsonsena_project2.data.dao.ProgressDao
import com.example.a210739_drnelsonsena_project2.data.model.LearningProgress

@Database(
    entities = [
        User::class,
        LearningProgress::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun progressDao(): ProgressDao
}