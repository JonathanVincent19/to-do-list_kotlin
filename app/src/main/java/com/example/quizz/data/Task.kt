package com.example.quizz.data

import java.util.Date

data class Task(
    val id: String = "",
    val name: String = "",
    val date: Date = Date(),
    val isCompleted: Boolean = false,
    val createdAt: Date = Date()
) {
    fun toMap(): Map<String, Any> {
        return mapOf(
            "name" to name,
            "date" to date,
            "isCompleted" to isCompleted,
            "createdAt" to createdAt
        )
    }
    
    companion object {
        fun fromMap(id: String, map: Map<String, Any>): Task {
            return Task(
                id = id,
                name = map["name"] as? String ?: "",
                date = (map["date"] as? com.google.firebase.Timestamp)?.toDate() ?: Date(),
                isCompleted = map["isCompleted"] as? Boolean ?: false,
                createdAt = (map["createdAt"] as? com.google.firebase.Timestamp)?.toDate() ?: Date()
            )
        }
    }
}
