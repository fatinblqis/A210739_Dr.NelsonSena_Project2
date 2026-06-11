package com.example.a210739_drnelsonsena_project2

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    // ================= AUTH STATE =================
    var isLoggedIn = mutableStateOf(false)
        private set

    var currentUser = mutableStateOf<UserData?>(null)
        private set

    var currentScreen = mutableStateOf("home")
        private set

    fun changeScreen(newScreen: String) {
        currentScreen.value = newScreen
    }

    // ================= COURSES =================
    private val _coursesList = mutableStateListOf<Course>()
    val coursesList: List<Course> = _coursesList

    // ================= GOALS =================
    var goal = mutableStateOf("")
        private set

    var motivation = mutableStateOf("")
        private set

    // ================= AUTH FUNCTIONS =================
    fun login(user: UserData) {
        currentUser.value = user
        isLoggedIn.value = true
    }

    fun logout() {
        currentUser.value = null
        isLoggedIn.value = false
    }

    fun updateProfile(username: String, matricNo: String) {
        currentUser.value = UserData(
            username = username,
            matricNo = matricNo
        )
    }

    // ================= COURSE FUNCTIONS =================
    fun addCourse(title: String) {
        if (title.isNotBlank()) {
            _coursesList.add(
                Course(
                    id = _coursesList.size + 1,
                    title = title,
                    lessons = (10..30).random(),
                    progress = (0..100).random().toFloat()
                )
            )
        }
    }

    fun deleteCourse(index: Int) {
        if (index in _coursesList.indices) {
            _coursesList.removeAt(index)
        }
    }

    fun toggleFavorite(index: Int) {
        if (index in _coursesList.indices) {
            _coursesList[index] = _coursesList[index].copy(
                isFavorited = !_coursesList[index].isFavorited
            )
        }
    }

    // ================= GOAL FUNCTIONS =================
    fun setGoal(newGoal: String, newMotivation: String) {
        goal.value = newGoal
        motivation.value = newMotivation
    }

    var showProfileDialog = mutableStateOf(false)
        private set

    fun openProfile() {
        showProfileDialog.value = true
    }

    fun closeProfile() {
        showProfileDialog.value = false
    }

    private val _goalsList = mutableStateListOf<Goal>()
    val goalsList: List<Goal> = _goalsList

    fun addGoal(title: String) {
        _goalsList.add(Goal(_goalsList.size + 1, title))
    }
}