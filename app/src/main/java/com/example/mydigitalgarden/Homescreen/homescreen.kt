package com.example.mydigitalgarden.Homescreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mydigitalgarden.ui.theme.GardenBackground
import com.example.mydigitalgarden.ui.theme.GardenGreen
import com.example.mydigitalgarden.ui.theme.GardenText
import com.example.mydigitalgarden.viewmodel.GardenViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Homescreen(
    onAddClick: () -> Unit,
    viewmodel: GardenViewModel = viewModel() // Use lowercase 'v' as defined in parameters
) {
    // 1. Corrected 'viewModel' to 'viewmodel' to match your parameter name
    val habitList by viewmodel.allHabits.collectAsState(initial = emptyList())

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
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // 2. Used 'habitList' correctly in the items block
            items(items = habitList, key = { it.id }) { habit ->
                // Ensure your Habitcompo parameter names match its definition
                Habitcompo(
                    name = habit.name,
                    streak = habit.streak,
                    Iscompleted = habit.isCompleted,
                    onCheckedChange = { isChecked ->
                        // 3. Use 'viewmodel' (parameter name) to update
                        viewmodel.toggleHabit(habit, isChecked)
                    }
                )
            }
        }
    }
}

private fun GardenViewModel.toggleHabit(
    habit: Habit,
    checked: Boolean
) {
}
