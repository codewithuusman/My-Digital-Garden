package com.example.mydigitalgarden.Homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding // Very common to use with fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.example.mydigitalgarden.ui.theme.GardenWhite

@Composable
fun Habitcompo(
    name: String,
    streak: Int,
    Iscompleted: Boolean,
    onCheckedChange: (Boolean) -> Unit,

)
{
    Row(
        modifier = Modifier
            .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 8.dp)
            .shadow(4.dp , shape = RoundedCornerShape(16.dp))
            .background(GardenWhite, shape= RoundedCornerShape(16.dp)),
        verticalAlignment = Alignment.CenterVertically
    )
}