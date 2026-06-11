package com.example.a210739_drnelsonsena_project2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a210739_drnelsonsena_project2.UserData
import com.example.a210739_drnelsonsena_project2.MainViewModel
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.a210739_drnelsonsena_project2.data.model.LearningProgress

@Composable
fun ProfileScreen(
    user: UserData,
    viewModel: MainViewModel,
    progressList: List<LearningProgress>
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // ================= TOP CARD =================
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // Profile circle
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .background(Color.Gray, CircleShape)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = user.username,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = user.matricNo,
                    fontSize = 13.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "🎓 Learning Level: Beginner",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ================= STATS CARDS =================
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatCard("Goals", "1")

            StatCard(
                "Lessons",
                progressList.sumOf { it.progressPercent / 10 }.toString()
            )

            StatCard(
                "Courses",
                progressList.size.toString()
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ================= EDIT BUTTON =================

        var showEditDialog by remember { mutableStateOf(false) }

        Button(
            onClick = {
                showEditDialog = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Edit Profile")
        }

        if (showEditDialog) {

            var newName by remember {
                mutableStateOf(user.username)
            }

            var newMatric by remember {
                mutableStateOf(user.matricNo)
            }

            AlertDialog(
                onDismissRequest = {
                    showEditDialog = false
                },
                title = {
                    Text("Edit Profile")
                },
                text = {
                    Column {

                        OutlinedTextField(
                            value = newName,
                            onValueChange = {
                                newName = it
                            },
                            label = {
                                Text("Name")
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = newMatric,
                            onValueChange = {
                                newMatric = it
                            },
                            label = {
                                Text("Matric Number")
                            }
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.updateProfile(
                                newName,
                                newMatric
                            )
                            showEditDialog = false
                        }
                    ) {
                        Text("Save")
                    }
                },
                dismissButton = {
                    Button(
                        onClick = {
                            showEditDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}

@Composable
fun StatCard(title: String, value: String) {
    Card(
        modifier = Modifier.size(100.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(title, fontSize = 12.sp, color = Color.Gray)
        }
    }
}