package com.example.a210739_drnelsonsena_project2

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a210739_drnelsonsena_project2.MainViewModel
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a210739_drnelsonsena_project2.ui.theme.AccentGreen
import com.example.a210739_drnelsonsena_project2.ui.theme.AccentPurple
import com.example.a210739_drnelsonsena_project2.ui.theme.BrainBridgeTheme
import com.example.a210739_drnelsonsena_project2.ui.theme.SuccessGreenDark
import com.example.a210739_drnelsonsena_project2.ui.theme.SuccessGreenLight
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import com.example.a210739_drnelsonsena_project2.screens.HomeScreen
import com.example.a210739_drnelsonsena_project2.screens.LearningScreen
import com.example.a210739_drnelsonsena_project2.screens.GoalsScreen
import com.example.a210739_drnelsonsena_project2.screens.SettingsScreen
import com.example.a210739_drnelsonsena_project2.screens.LoginScreen
import com.example.a210739_drnelsonsena_project2.screens.ProfileScreen
import com.example.a210739_drnelsonsena_project2.screens.ManageProgressScreen
import androidx.room.Room
import com.example.a210739_drnelsonsena_project2.data.database.AppDatabase
import com.example.a210739_drnelsonsena_project2.data.dao.UserDao
import com.example.a210739_drnelsonsena_project2.data.model.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.a210739_drnelsonsena_project2.data.model.LearningProgress

// ================= DATA CLASSES =================

data class UserData(
    val username: String,
    val matricNo: String
)

data class Course(
    val id: Int,
    val title: String,
    val lessons: Int,
    val progress: Float,
    var isFavorited: Boolean = false
)

data class Goal(
    val id: Int,
    val title: String,
    val isCompleted: Boolean = false
)

// ================= MAIN ACTIVITY =================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "learning_db"
        ).build()

        val progressViewModel = ProgressViewModel(db.progressDao())

        setContent {
            var darkModeEnabled by remember { mutableStateOf(false) }
            val viewModel: MainViewModel = viewModel()

            BrainBridgeTheme(darkTheme = darkModeEnabled) {

                if (viewModel.isLoggedIn.value && viewModel.currentUser.value != null) {

                    BrainBridgeApp(
                        user = viewModel.currentUser.value!!,
                        darkModeEnabled = darkModeEnabled,
                        onToggleDarkMode = { darkModeEnabled = it },
                        viewModel = viewModel,
                        progressViewModel = progressViewModel
                    )

                } else {
                    LoginScreen(onLogin = { user ->
                        viewModel.login(user)
                    })
                }
            }
        }
    }
}

// ================= BRAIN BRIDGE APP =================

@Composable
fun BrainBridgeApp(
    user: UserData,
    darkModeEnabled: Boolean,
    onToggleDarkMode: (Boolean) -> Unit,
    viewModel: MainViewModel,
    progressViewModel: ProgressViewModel
) {

    val screen = viewModel.currentScreen.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (darkModeEnabled)
                    Color(0xFF101C2C)
                else
                    MaterialTheme.colorScheme.background
            )
    ) {
        HeaderSection(user, screen)

        Box(modifier = Modifier.weight(1f)) {
            when (screen) {
                "home" -> HomeScreen(user, viewModel)
                "learning" -> LearningScreen(
                    progressViewModel,
                    viewModel
                )
                "goals" -> GoalsScreen(viewModel)
                "settings" -> SettingsScreen(darkModeEnabled, onToggleDarkMode)
                "profile" -> ProfileScreen(
                    user = user,
                    viewModel = viewModel,
                    progressList = progressViewModel.progressList.value
                )
                "manage_progress" -> ManageProgressScreen(
                    viewModel = progressViewModel,
                    mainViewModel = viewModel
                )
            }
        }

        BottomNavigationBar(screen) {
            viewModel.changeScreen(it)
        }

        if (viewModel.showProfileDialog.value) {
            ProfileScreen(
                user = viewModel.currentUser.value!!,
                viewModel = viewModel,
                progressList = progressViewModel.progressList.value
            )
        }
    }
}

// ================= HEADER SECTION =================

@Composable
fun HeaderSection(user: UserData, screen: String) {

    var showNotificationDialog by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary)
            .padding(horizontal = 16.dp, vertical = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.Person,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(15.dp))

        Column(modifier = Modifier.weight(1f)) {

            Text(
                text = when(screen) {
                    "home" -> "Home"
                    "learning" -> "Learning"
                    "goals" -> "Goals"
                    "settings" -> "Settings"
                    "profile" -> "Profile"
                    else -> "BrainBridge"
                },
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 25.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }

    // ================= POPUP =================
    if (showNotificationDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = {
                showNotificationDialog = false
            },
            title = {
                Text("Notifications")
            },
            text = {
                Text("Turn on notifications to stay updated with your learning progress.")
            },
            confirmButton = {
                Button(onClick = {
                    showNotificationDialog = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                Button(onClick = {
                    showNotificationDialog = false
                }) {
                    Text("Cancel")
                }
            }
        )
    }
}


// ================= BOTTOM NAVIGATION BAR =================

@Composable
fun BottomNavigationBar(currentScreen: String, onScreenChange: (String) -> Unit) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = currentScreen == "home",
            onClick = { onScreenChange("home") },
            icon = { Icon(Icons.Default.Home, null, modifier = Modifier.size(20.dp)) },
            label = { Text("Home", fontSize = 10.sp) }
        )
        NavigationBarItem(
            selected = currentScreen == "learning",
            onClick = { onScreenChange("learning") },
            icon = {
                Icon(
                    Icons.Default.Person,
                    null,
                    modifier = Modifier.size(22.dp)
                )
            },
            label = { Text("Learning", fontSize = 10.sp) }
        )
        NavigationBarItem(
            selected = currentScreen == "goals",
            onClick = { onScreenChange("goals") },
            icon = {
                Icon(
                    Icons.Default.DateRange,
                    null,
                    modifier = Modifier.size(22.dp)
                )
            },
            label = { Text("Goals", fontSize = 10.sp) }
        )
        NavigationBarItem(
            selected = currentScreen == "settings",
            onClick = { onScreenChange("settings") },
            icon = {
                Icon(
                    Icons.Default.Settings,
                    null,
                    modifier = Modifier.size(22.dp)
                )
            },
            label = { Text("Settings", fontSize = 10.sp) }
        )

        NavigationBarItem(
            selected = currentScreen == "profile",
            onClick = { onScreenChange("profile") },
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Profile") }
        )
    }
}


// ================= PREVIEW =================



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLoginScreen() {
    BrainBridgeTheme {
        LoginScreen(onLogin = {})
    }
}
