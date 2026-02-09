package com.example.mydigitalgarden.Database

import androidx.room.*
import com.example.mydigitalgarden.Homescreen.Habit
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {

    // 1. Get all habits (Flow updates the UI automatically when data changes!)
    @Query("SELECT * FROM habit_table ORDER BY id DESC")
    fun getAllHabits(): Flow<List<Habit>>

    // 2. Add a new habit
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: Habit)

    // 3. Update a habit (e.g., when you mark it as completed)
    @Update
    suspend fun updateHabit(habit: Habit)

    // 4. Delete a habit (if you want to remove it)
    @Delete
    suspend fun deleteHabit(habit: Habit)
}