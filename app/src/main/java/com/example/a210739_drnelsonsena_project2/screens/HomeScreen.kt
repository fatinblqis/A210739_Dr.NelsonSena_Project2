package com.example.a210739_drnelsonsena_project2.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a210739_drnelsonsena_project2.ui.theme.*
import com.example.a210739_drnelsonsena_project2.UserData
import com.example.a210739_drnelsonsena_project2.MainViewModel

@Composable
fun HomeScreen(user: UserData, viewModel: MainViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ){
        // 👇 ONLY HOME SCREEN HEADER
        Text(
            text = "Hi ${user.username} 👋",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.primary
        )

        WelcomeMessageCard(user.username)

        Spacer(modifier = Modifier.height(12.dp))

        SearchBar()

        Spacer(modifier = Modifier.height(16.dp))
        SDG4InfoCard()
        Spacer(modifier = Modifier.height(16.dp))
        CategoryChips()
        Spacer(modifier = Modifier.height(16.dp))
        FeaturedCourses()

        val coursesList = viewModel.coursesList

        Spacer(modifier = Modifier.height(16.dp))

        val textColor = if (MaterialTheme.colorScheme.background == Color(0xFF101C2C))
            Color.White
        else
            Color(0xFF1976D2)



        Spacer(modifier = Modifier.height(80.dp))
    }
}

// ================= WELCOME MESSAGE CARD =================

@Composable
fun WelcomeMessageCard(name: String) {
    var customGreeting by remember { mutableStateOf("") }
    var displayGreeting by remember { mutableStateOf("") }
    var showGreeting by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),

        shape = RoundedCornerShape(20.dp),

        elevation = CardDefaults.cardElevation(4.dp),

        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ){
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "🎓 Welcome to BrainBridge",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = customGreeting,
                onValueChange = { customGreeting = it },
                placeholder = { Text("What would you like to learn today?") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                    cursorColor = MaterialTheme.colorScheme.primary,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                singleLine = false
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    if (customGreeting.isNotEmpty()) {
                        displayGreeting = "$name, great! Let's focus on:\n$customGreeting"
                        showGreeting = true
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Set Today's Goal")
            }

            AnimatedVisibility(
                visible = showGreeting && customGreeting.isNotEmpty(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = SuccessGreenLight),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "$displayGreeting\n🎉 Good luck!",
                        modifier = Modifier.padding(10.dp),
                        color = SuccessGreenDark,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                }
            }

        }
    }
}

// ================= SDG4 INFO CARD =================

@Composable
fun SDG4InfoCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "🎯 SDG 4: Quality Education",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Ensure inclusive and equitable quality education for all. Bridge the gap in learning opportunities.",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                lineHeight = 14.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("📚 Learn", "🎓 Improve", "✨ Achieve").forEach { tag ->
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFE3F2FD), RoundedCornerShape(16.dp))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(tag, fontSize = 10.sp, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}

@Composable
fun SearchBar() {
    var searchText by remember { mutableStateOf("") }
    var searchResult by remember { mutableStateOf("") }
    var hasSearched by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
                .padding(horizontal = 12.dp, vertical = 10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(20.dp))

            Spacer(modifier = Modifier.width(8.dp))

            TextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                    hasSearched = false
                },
                placeholder = { Text("Search courses...") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),

                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                searchResult = searchText
                hasSearched = true
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Search")
        }

        if (hasSearched && searchResult.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
            ) {
                Text(
                    text = "Found: $searchResult",
                    modifier = Modifier.padding(12.dp),
                    color = Color(0xFF2E7D32),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}


// ================= CATEGORY CHIPS =================

@Composable
fun CategoryChips() {
    val categories = listOf("Data Analyst", "Data Science", "English", "Programming", "Software Design")

    Text(
        text = "Categories",
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(bottom = 8.dp)
    )

    Row(
        modifier = Modifier
            .horizontalScroll(rememberScrollState())
            .fillMaxWidth()
    ) {
        categories.forEach { category ->
            Box(
                modifier = Modifier
                    .padding(end = 8.dp)
                    .background(Color(0xFFE3F2FD), RoundedCornerShape(20.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(category, fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

// ================= FEATURED COURSES =================

@Composable
fun FeaturedCourses() {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Featured Courses",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Text("See All", color = MaterialTheme.colorScheme.secondary, fontSize = 11.sp)
        }

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .fillMaxWidth()
        ) {
            FeatureCard("Data Science", MaterialTheme.colorScheme.secondary, "24 lessons")
            FeatureCard("Data Analyst", AccentGreen, "18 lessons")
            FeatureCard("Web Programming", AccentPurple, "20 lessons")
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    color: Color,
    lessons: String
) {
    Card(
        modifier = Modifier
            .padding(end = 12.dp)
            .size(140.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )

            Text(
                text = lessons,
                color = Color.White,
                fontSize = 11.sp
            )
        }
    }
}
