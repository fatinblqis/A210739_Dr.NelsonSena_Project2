package com.example.a210739_drnelsonsena_project2.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a210739_drnelsonsena_project2.ProgressViewModel
import com.example.a210739_drnelsonsena_project2.data.model.LearningProgress
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun ProgressScreen(viewModel: ProgressViewModel, userId: Int) {

    val progressList = viewModel.progressList.value

    Column(modifier = Modifier.padding(16.dp)) {

        Text("My Learning Progress")

        Spacer(modifier = Modifier.height(10.dp))

        progressList.forEach { item ->

            Column(modifier = Modifier.padding(vertical = 8.dp)) {

                Text(text = item.topicName)
                Text(text = "${item.progressPercent}%")

                LinearProgressIndicator(
                    progress = item.progressPercent / 100f
                )
            }
        }
    }
}