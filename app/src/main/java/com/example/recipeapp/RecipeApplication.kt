package com.example.recipeapp

import android.app.Application
import com.example.recipeapp.data.RecipeDatabase
import com.example.recipeapp.data.RecipeRepository

class RecipeApplication : Application() {
    val database by lazy { RecipeDatabase.getDatabase(this) }
    val repository by lazy { RecipeRepository(database.recipeDao()) }
}