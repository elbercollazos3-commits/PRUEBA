package com.lifequest.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey(autoGenerate = false)
    val id: Long = 1, // Single user profile
    val level: Int = 1,
    val xp: Int = 0,
    val coins: Int = 0,
    val totalTasksCompleted: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val avatarSkin: String = "default",
    val avatarHat: String = "none",
    val avatarWeapon: String = "none",
    val avatarPet: String = "none",
    val createdAt: Long = System.currentTimeMillis()
)