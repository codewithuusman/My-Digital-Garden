package com.example.mydigitalgarden.Addhabit

import android.R.attr.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Addhabit(
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit
){
    var habitname by remember { mutableStateOf("") }
    var streakfreaquency by remember { mutableStateOf("Daily") }

    Scaffold (
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Plant a seed", fontWeight = FontWeight.Bold)
                },
                navigationIcon = { // Note the lowercase 'n'
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack, // Plural Icons
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp), // Screen Padding
            verticalArrangement = Arrangement.spacedBy(24.dp) // Spacing between components
        )

    }
}