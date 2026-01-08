package com.lifequest.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "achievements")
data class Achievement(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val xpReward: Int,
    val coinReward: Int,
    val icon: String, // Resource name or identifier
    val unlocked: Boolean = false,
    val unlockedAt: Date? = null,
    val requirement: String, // e.g., "complete_10_tasks", "30_day_streak"
    val requirementValue: Int = 0,
    val currentValue: Int = 0
)