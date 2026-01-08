package com.lifequest.data.dao

import androidx.room.*
import com.lifequest.models.Achievement
import kotlinx.coroutines.flow.Flow

@Dao
interface AchievementDao {
    @Query("SELECT * FROM achievements ORDER BY unlocked DESC, title ASC")
    fun getAllAchievements(): Flow<List<Achievement>>
    
    @Query("SELECT * FROM achievements WHERE id = :id")
    suspend fun getAchievementById(id: Long): Achievement?
    
    @Insert
    suspend fun insertAchievement(achievement: Achievement): Long
    
    @Update
    suspend fun updateAchievement(achievement: Achievement)
    
    @Query("UPDATE achievements SET unlocked = :unlocked, unlockedAt = :unlockedAt, currentValue = :currentValue WHERE id = :id")
    suspend fun updateAchievementProgress(id: Long, unlocked: Boolean, unlockedAt: Long?, currentValue: Int)
    
    @Query("SELECT * FROM achievements WHERE unlocked = 1")
    fun getUnlockedAchievements(): Flow<List<Achievement>>
    
    @Query("SELECT * FROM achievements WHERE unlocked = 0")
    fun getLockedAchievements(): Flow<List<Achievement>>
}