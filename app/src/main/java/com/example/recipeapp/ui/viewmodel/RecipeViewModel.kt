package com.example.recipeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.data.Recipe
import com.example.recipeapp.data.RecipeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

class RecipeViewModel(private val repository: RecipeRepository) : ViewModel() {

    val recipes: StateFlow<List<Recipe>> = repository.allRecipes
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    suspend fun getRecipe(id: String): Recipe? {
        return repository.getRecipeById(id)
    }

    fun saveRecipe(id: String?, title: String, ingredients: String, instructions: String, timeMinutes: Int) {
        viewModelScope.launch {
            val recipeId = id ?: UUID.randomUUID().toString()
            val recipe = Recipe(recipeId, title, ingredients, instructions, timeMinutes)
            repository.insert(recipe)
        }
    }

    fun deleteRecipe(id: String) {
        viewModelScope.launch {
            repository.delete(id)
        }
    }
}

class RecipeViewModelFactory(private val repository: RecipeRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RecipeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RecipeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}