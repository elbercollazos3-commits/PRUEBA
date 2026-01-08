package com.lifequest.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val priority: Priority = Priority.MEDIUM,  // HIGH, MEDIUM, LOW
    val urgency: Urgency = Urgency.NOT_URGENT,  // URGENT, NOT_URGENT
    val xpReward: Int = 10,
    val coinReward: Int = 5,
    val dueDate: Date? = null,
    val completed: Boolean = false,
    val completedAt: Date? = null,
    val createdAt: Date = Date()
)

enum class Priority {
    LOW, MEDIUM, HIGH
}

enum class Urgency {
    URGENT, NOT_URGENT
}