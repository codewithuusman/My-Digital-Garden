package com.example.mydigitalgarden.Addhabit

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mydigitalgarden.viewmodel.GardenViewModel

val GardenGreen = Color(0xFF2E7D32)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Addhabit(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    viewModel: GardenViewModel = viewModel()
) {
    // Variable names used here must match what is used inside the Button
    var habitname by remember { mutableStateOf("") }
    var streakfreaquency by remember { mutableStateOf("Daily") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Plant a seed", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            OutlinedTextField(
                value = habitname,
                onValueChange = { habitname = it },
                label = { Text("Habit Name") },
                placeholder = { Text("Enter Habit Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GardenGreen,
                    focusedLabelColor = GardenGreen
                )
            )

            Column {
                Text("Frequency", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    listOf("Daily", "Weekly").forEach { freq ->
                        val isSelected = streakfreaquency == freq
                        Box(
                            modifier = Modifier
                                .background(
                                    color = if (isSelected) GardenGreen else Color.Transparent,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isSelected) GardenGreen else Color.Gray,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable { streakfreaquency = freq }
                                .padding(horizontal = 24.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = freq,
                                color = if (isSelected) Color.White else Color.Gray
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    // FIX: Ensure variable names match your 'by remember' declarations
                    if (habitname.isNotEmpty()) {
                        viewModel.addHabit(habitname, streakfreaquency)
                        onSaveClick()
                    } // Fixed the trailing comma syntax error here
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GardenGreen,
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Plant it", fontSize = 18.sp, color = Color.White)
            }
        }
    }}