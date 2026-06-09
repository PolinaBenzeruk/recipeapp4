package com.example.recipeapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "recipes_table")
data class Recipe(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val title: String,
    val ingredients: String,
    val instructions: String,
    val timeMinutes: Int
)