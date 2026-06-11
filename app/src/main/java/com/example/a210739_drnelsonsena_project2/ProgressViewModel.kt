package com.example.a210739_drnelsonsena_project2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import com.example.a210739_drnelsonsena_project2.data.dao.ProgressDao
import kotlinx.coroutines.launch
import com.example.a210739_drnelsonsena_project2.data.model.LearningProgress

class ProgressViewModel(private val dao: ProgressDao) : ViewModel() {

    val progressList = mutableStateOf<List<LearningProgress>>(emptyList())

    fun addProgress(progress: LearningProgress) {
        viewModelScope.launch {
            dao.insertProgress(progress)
        }
    }

    fun insertProgress(progress: LearningProgress) {
        viewModelScope.launch {
            dao.insertProgress(progress)
        }
    }

    fun deleteProgress(progress: LearningProgress) {
        viewModelScope.launch {
            dao.deleteProgress(progress)
        }
    }

    fun loadUserProgress(userId: Int) {
        viewModelScope.launch {
            dao.getProgressByUser(userId).collect { data ->
                progressList.value = data
            }
        }
    }

    fun updateProgress(progress: LearningProgress) {
        viewModelScope.launch {
            dao.updateProgress(progress)
        }
    }

}