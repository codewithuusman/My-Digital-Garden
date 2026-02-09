package com.example.mydigitalgarden.Homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.* // Imports all layout tools
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star // Using a default icon for safety
import androidx.compose.material3.* // Imports Checkbox, Icon, Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Ensure these match your actual package theme paths
import com.example.mydigitalgarden.ui.theme.GardenBackground
import com.example.mydigitalgarden.ui.theme.GardenGreen
import com.example.mydigitalgarden.ui.theme.GardenText
import com.example.mydigitalgarden.ui.theme.GardenWhite
import androidx.room.Entity
import androidx.room.PrimaryKey

// FIX 1: The Data Class is now OUTSIDE the function
@Entity(tableName = "habit_table")
data class Habit(
    @PrimaryKey(autoGenerate = true) // Room will automatically set ID: 1, 2, 3...
    val id: Int = 0,

    val name: String,
    val frequency: String, // We added this in Screen 2 ("Daily" or "Weekly")
    val streak: Int = 0,
    val isCompleted: Boolean = false,
    val lastCompletedDate: Long = 0L
)

@Composable
fun Habitcompo(
    name: String,
    streak: Int,
    Iscompleted: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp) // External Margin
            .shadow(4.dp, shape = RoundedCornerShape(16.dp))
            .background(GardenWhite, shape = RoundedCornerShape(16.dp))
            .padding(16.dp), // FIX 2: Internal Padding (so text isn't touching edges)
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(GardenBackground, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            // FIX 3: Using a built-in icon so it doesn't crash if you lack the drawable
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Icon",
                tint = GardenGreen
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = GardenText
            )
            Text(
                text = "Streak: $streak days",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }

        Checkbox(
            checked = Iscompleted,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = GardenGreen,
                checkmarkColor = Color.White
            )
        )
    }
}