package com.example.a210739_drnelsonsena_project2.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import com.example.a210739_drnelsonsena_project2.ProgressViewModel
import com.example.a210739_drnelsonsena_project2.MainViewModel
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.Alignment

@Composable
fun ManageProgressScreen(
    viewModel: ProgressViewModel,
    mainViewModel: MainViewModel
) {
    val progressList = viewModel.progressList.value

    Column(modifier = Modifier.fillMaxSize()) {

        // ================= TOP BAR (BACK BUTTON) =================
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {
                mainViewModel.changeScreen("learning")
            }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = contentColorFor(MaterialTheme.colorScheme.surface)
                )
            }

            Text(
                text = "\uD83D\uDCCA Manage Progress",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // ================= LIST =================
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(progressList) { item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {

                        Text(
                            text = item.topicName,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )

                        Text("${item.progressPercent}%")

                        Row (
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Button(onClick = {
                                viewModel.updateProgress(
                                    item.copy(
                                        progressPercent = (item.progressPercent + 10).coerceAtMost(100)
                                    )
                                )
                            }) {
                                Text("+10%")
                            }

                            Button(onClick = {
                                viewModel.deleteProgress(item)
                            }) {
                                Text("Delete")
                            }

                            IconButton(onClick = {
                                viewModel.updateProgress(
                                    item.copy(isFavorite = !item.isFavorite)
                                )
                            }) {
                                Icon(
                                    imageVector =
                                        if (item.isFavorite)
                                            Icons.Default.Favorite
                                        else
                                            Icons.Default.FavoriteBorder,
                                    contentDescription = null
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

