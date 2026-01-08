package com.lifequest.data.dao

import androidx.room.*
import com.lifequest.models.Habit
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Query("SELECT * FROM habits ORDER BY name ASC")
    fun getAllHabits(): Flow<List<Habit>>
    
    @Query("SELECT * FROM habits WHERE id = :id")
    suspend fun getHabitById(id: Long): Habit?
    
    @Insert
    suspend fun insertHabit(habit: Habit): Long
    
    @Update
    suspend fun updateHabit(habit: Habit)
    
    @Delete
    suspend fun deleteHabit(habit: Habit)
    
    @Query("DELETE FROM habits WHERE id = :id")
    suspend fun deleteHabitById(id: Long)
    
    @Query("UPDATE habits SET currentStreak = :currentStreak, longestStreak = :longestStreak, completedToday = :completedToday, lastCompletedDate = :lastCompletedDate WHERE id = :id")
    suspend fun updateHabitStreak(id: Long, currentStreak: Int, longestStreak: Int, completedToday: Boolean, lastCompletedDate: Long?)
}