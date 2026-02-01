package com.example.mydigitalgarden.Homescreen

import android.R.attr.text
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding // Very common to use with fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mydigitalgarden.ui.theme.GardenBackground
import com.example.mydigitalgarden.ui.theme.GardenGreen
import com.example.mydigitalgarden.ui.theme.GardenText
import com.example.mydigitalgarden.ui.theme.GardenWhite
import com.example.mydigitalgarden.R



@Composable
fun Habitcompo(
    name: String,
    streak: Int,
    Iscompleted: Boolean,
    onCheckedChange: (Boolean) -> Unit,

)
{
    data class Habit(
        val name: String,
        val streak: Int,
        val isCompleted: Boolean
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(4.dp , shape = RoundedCornerShape(16.dp))
            .background(GardenWhite, shape= RoundedCornerShape(16.dp)),
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(
            modifier= Modifier
                .size(40.dp)
                .background(GardenBackground, CircleShape),
                contentAlignment = Alignment.Center
        ){
            Icon(
                painter = painterResource(id = R.drawable.ic_water_drop_24),
                contentDescription = " Icon",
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