package com.example.mydigitalgarden.Homescreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.mydigitalgarden.ui.theme.GardenBackground
import com.example.mydigitalgarden.ui.theme.GardenGreen
import com.example.mydigitalgarden.ui.theme.GardenText
import androidx.compose.foundation.lazy.items

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Homescreen(onAddClick: () -> Unit) {
    val myHabitList = listOf(
        Habit("Drink Water", 5, true),
        Habit("Read 10 Pages", 2, false),
        Habit("Code Kotlin", 12, false),
        Habit("Walk the Dog", 0, false),
        Habit("Meditate", 3, true)
    )
    Scaffold(
        containerColor = GardenBackground,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "My Garden",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = GardenText
                        )
                        Text(
                            text = "Keep your streak alive!",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = GardenBackground
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = GardenGreen,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Habit")
            }
        }
    ) { paddingValues -> // Changed 'PaddingValues' to 'paddingValues' (lowercase is standard)
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Changed to a standard loop for clarity
            items(items = myHabitList) { habit ->
                Habitcompo(
                    name = habit.name,           // Use data from the list
                    streak = habit.streak,       // Use data from the list
                    Iscompleted = habit.isCompleted,
                    onCheckedChange = { /* We will fix this later */}
                )



                    }
        }
    }
}