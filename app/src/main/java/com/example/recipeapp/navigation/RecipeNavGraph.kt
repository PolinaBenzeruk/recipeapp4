package com.example.recipeapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipeapp.ui.screens.AddRecipeScreen
import com.example.recipeapp.ui.screens.DetailsRecipeScreen
import com.example.recipeapp.ui.screens.RecipesListScreen
import com.example.recipeapp.ui.viewmodel.RecipeViewModel

@Composable
fun RecipeAppNavGraph(viewModel: RecipeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {

        composable("list") {
            RecipesListScreen(navController, viewModel)
        }

        composable(
            route = "add?recipeId={recipeId}",
            arguments = listOf(navArgument("recipeId") {
                type = NavType.StringType; nullable = true
            })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId")
            AddRecipeScreen(navController, viewModel, recipeId)
        }

        composable(
            route = "details/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.StringType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId") ?: ""
            DetailsRecipeScreen(navController, viewModel, recipeId)
        }
    }
}