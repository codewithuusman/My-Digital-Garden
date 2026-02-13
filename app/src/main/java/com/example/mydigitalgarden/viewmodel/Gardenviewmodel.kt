package com.example.mydigitalgarden.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydigitalgarden.Database.HabitDatabase
import com.example.mydigitalgarden.Homescreen.Habit
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GardenViewModel(application: Application) : AndroidViewModel(application) {

    // 1. Get the DAO (The tool to talk to the DB)
    private val habitDao = HabitDatabase.getDatabase(application).habitDao()

    // 2. The Data Stream (The "Ingredients")
    // This converts the Flow from Room into a StateFlow that Compose can watch
    val allHabits: StateFlow<List<Habit>> = habitDao.getAllHabits()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000), // Stop updates if UI is gone for 5s
            initialValue = emptyList() // Start with an empty list
        )
// Inside Gardenviewmodel.kt

    fun toggleHabit(habit: Habit, isChecked: Boolean) {
        viewModelScope.launch {
            // This updates the completion status in your database
            val updatedHabit = habit.copy(isCompleted = isChecked)
            habitDao.updateHabit(updatedHabit)
        }
    }


    // Add a new habit
    fun addHabit(name: String, frequency: String) {
        viewModelScope.launch {
            val newHabit = Habit(
                name = name,
                frequency = frequency,
                streak = 0,
                isCompleted = false
            )
            habitDao.insertHabit(newHabit)
        }
    }


    fun updateHabit(habit: Habit) {
        viewModelScope.launch {
            habitDao.updateHabit(habit)
        }
    }

    // Delete
    fun deleteHabit(habit: Habit) {
        viewModelScope.launch {
            habitDao.deleteHabit(habit)
        }
    }
}