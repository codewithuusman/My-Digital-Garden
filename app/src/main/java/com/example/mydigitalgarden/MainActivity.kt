package com.example.mydigitalgarden

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mydigitalgarden.Addhabit.Addhabit
import com.example.mydigitalgarden.Homescreen.Homescreen
import com.example.mydigitalgarden.ui.theme.MyDigitalGardenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyDigitalGardenTheme {
                val navcontroller = rememberNavController()

                NavHost(
                    navController = navcontroller,
                    startDestination = "homescreen"
                ) {
                    // Route 1: Home
                    composable("homescreen") {
                        Homescreen(
                            onAddClick = { navcontroller.navigate("addhabit") }
                        )
                    }

                    // Route 2: Add Habit (Route name must match the navigate call above)
                    composable("addhabit") {
                        Addhabit(
                            onBackClick = {
                                navcontroller.navigateUp()
                            },
                            onSaveClick = {
                                // Logic for saving will go here later
                                navcontroller.navigateUp()
                            }
                        )
                    }
                }
            }
        }
    }
}