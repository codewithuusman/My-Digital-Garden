package com.example.mydigitalgarden

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mydigitalgarden.Homescreen.Homescreen
import com.example.mydigitalgarden.ui.theme.MyDigitalGardenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // You likely have a theme wrapper here (e.g., MyDigitalGardenTheme)
            // Keep the theme, but replace the content inside it.
            MyDigitalGardenTheme {
                // Call your new screen function here!
                Homescreen()
            }
        }
    }
}

