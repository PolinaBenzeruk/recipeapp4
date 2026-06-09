package com.example.recipeapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.recipeapp.ui.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(navController: NavController, viewModel: RecipeViewModel, recipeId: String?) {
    var title by remember { mutableStateOf("") }
    var ingredients by remember { mutableStateOf("") }
    var instructions by remember { mutableStateOf("") }
    var timeMinutes by remember { mutableStateOf("") }

    LaunchedEffect(recipeId) {
        if (recipeId != null) {
            val recipe = viewModel.getRecipe(recipeId)
            if (recipe != null) {
                title = recipe.title
                ingredients = recipe.ingredients
                instructions = recipe.instructions
                timeMinutes = recipe.timeMinutes.toString()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(if (recipeId == null) "Новий рецепт" else "Редагування") })
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Назва рецепту") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = ingredients,
                onValueChange = { ingredients = it },
                label = { Text("Інгредієнти") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
            OutlinedTextField(
                value = instructions,
                onValueChange = { instructions = it },
                label = { Text("Інструкції приготування") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4
            )
            OutlinedTextField(
                value = timeMinutes,
                onValueChange = { timeMinutes = it },
                label = { Text("Час приготування (хв)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(onClick = { navController.popBackStack() }) {
                    Text("Скасувати")
                }
                Button(onClick = {
                    val time = timeMinutes.toIntOrNull() ?: 0
                    if (title.isNotBlank()) {
                        viewModel.saveRecipe(recipeId, title, ingredients, instructions, time)
                        navController.popBackStack()
                    }
                }) {
                    Text("Зберегти")
                }
            }
        }
    }
}