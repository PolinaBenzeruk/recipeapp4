package com.example.recipeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipeapp.navigation.RecipeAppNavGraph
import com.example.recipeapp.ui.theme.RecipeAppTheme
import com.example.recipeapp.ui.viewmodel.RecipeViewModel
import com.example.recipeapp.ui.viewmodel.RecipeViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecipeAppTheme {
                val app = application as RecipeApplication
                val viewModel: RecipeViewModel = viewModel(
                    factory = RecipeViewModelFactory(app.repository)
                )

                RecipeAppNavGraph(viewModel = viewModel)
            }
        }
    }
}