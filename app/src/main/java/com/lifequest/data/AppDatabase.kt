package com.lifequest.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.lifequest.data.dao.AchievementDao
import com.lifequest.data.dao.HabitDao
import com.lifequest.data.dao.TaskDao
import com.lifequest.data.dao.UserProfileDao
import com.lifequest.models.Achievement
import com.lifequest.models.Habit
import com.lifequest.models.Task
import com.lifequest.models.UserProfile

@Database(
    entities = [Task::class, Habit::class, UserProfile::class, Achievement::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun habitDao(): HabitDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun achievementDao(): AchievementDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "lifequest_database"
                )
                .fallbackToDestructiveMigration() // Recreate database on schema changes during development
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}