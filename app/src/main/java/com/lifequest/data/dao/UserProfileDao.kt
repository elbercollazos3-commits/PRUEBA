package com.lifequest.data.dao

import androidx.room.*
import com.lifequest.models.UserProfile
import kotlinx.coroutines.flow.Flow

@Dao
interface UserProfileDao {
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun getUserProfile(): Flow<UserProfile?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProfile(userProfile: UserProfile)
    
    @Update
    suspend fun updateUserProfile(userProfile: UserProfile)
    
    @Query("UPDATE user_profile SET level = :level, xp = :xp, coins = :coins, totalTasksCompleted = :totalTasksCompleted, currentStreak = :currentStreak, longestStreak = :longestStreak, avatarSkin = :avatarSkin, avatarHat = :avatarHat, avatarWeapon = :avatarWeapon, avatarPet = :avatarPet WHERE id = 1")
    suspend fun updateUserStats(level: Int, xp: Int, coins: Int, totalTasksCompleted: Int, currentStreak: Int, longestStreak: Int, avatarSkin: String, avatarHat: String, avatarWeapon: String, avatarPet: String)
    
    @Query("UPDATE user_profile SET xp = :xp, coins = :coins WHERE id = 1")
    suspend fun updateXpAndCoins(xp: Int, coins: Int)
    
    @Query("UPDATE user_profile SET totalTasksCompleted = :totalTasksCompleted WHERE id = 1")
    suspend fun updateTotalTasksCompleted(totalTasksCompleted: Int)
    
    @Query("UPDATE user_profile SET currentStreak = :currentStreak, longestStreak = :longestStreak WHERE id = 1")
    suspend fun updateStreaks(currentStreak: Int, longestStreak: Int)
    
    @Query("UPDATE user_profile SET avatarSkin = :avatarSkin, avatarHat = :avatarHat, avatarWeapon = :avatarWeapon, avatarPet = :avatarPet WHERE id = 1")
    suspend fun updateAvatar(avatarSkin: String, avatarHat: String, avatarWeapon: String, avatarPet: String)
}