package com.example.recipeapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.recipeapp.data.Recipe
import com.example.recipeapp.ui.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsRecipeScreen(navController: NavController, viewModel: RecipeViewModel, recipeId: String) {
    var recipe by remember { mutableStateOf<Recipe?>(null) }

    LaunchedEffect(recipeId) {
        recipe = viewModel.getRecipe(recipeId)
    }

    val currentRecipe = recipe ?: return

    val difficulty = when {
        currentRecipe.timeMinutes < 30 -> "Легко"
        currentRecipe.timeMinutes in 30..60 -> "Середньо"
        else -> "Складно"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Деталі рецепту") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = currentRecipe.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)

            Text(text = "Складність: $difficulty", color = MaterialTheme.colorScheme.primary)
            Text(text = "Час приготування: ${currentRecipe.timeMinutes} хв")

            HorizontalDivider()

            Text(text = "Інгредієнти:", fontWeight = FontWeight.Bold)
            Text(text = currentRecipe.ingredients)

            HorizontalDivider()

            Text(text = "Інструкція:", fontWeight = FontWeight.Bold)
            Text(text = currentRecipe.instructions)

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { navController.popBackStack() }) {
                    Text("Назад")
                }
                Button(onClick = { navController.navigate("add?recipeId=${currentRecipe.id}") }) {
                    Text("Редагувати")
                }
                Button(
                    onClick = {
                        viewModel.deleteRecipe(currentRecipe.id)
                        navController.popBackStack()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Видалити")
                }
            }
        }
    }
}