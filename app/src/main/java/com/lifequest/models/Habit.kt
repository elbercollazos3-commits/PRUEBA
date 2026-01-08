package com.lifequest.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String = "",
    val xpReward: Int = 5,
    val coinReward: Int = 2,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val completedToday: Boolean = false,
    val lastCompletedDate: Date? = null,
    val createdAt: Date = Date(),
    val reminderTime: String? = null // Format: "HH:mm"
)