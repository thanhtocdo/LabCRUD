package com.example.labcrud.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.labcrud.R
import com.example.labcrud.ui.screens.*
import com.example.labcrud.viewmodel.CategoryViewModel

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Home : Screen("home", "Trang chủ", Icons.Default.Home)
    object About : Screen("about", "Giới thiệu", Icons.Default.Info)
    object EditCategory : Screen("edit_category/{categoryId}", "Sửa thể loại", Icons.Default.Home)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    viewModel: CategoryViewModel
) {
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                
                NavigationBarItem(
                    icon = { Icon(Screen.Home.icon, contentDescription = Screen.Home.title) },
                    label = { Text(stringResource(R.string.home)) },
                    selected = currentRoute == Screen.Home.route,
                    onClick = {
                        if (currentRoute != Screen.Home.route) {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
                
                NavigationBarItem(
                    icon = { Icon(Screen.About.icon, contentDescription = Screen.About.title) },
                    label = { Text(stringResource(R.string.about)) },
                    selected = currentRoute == Screen.About.route,
                    onClick = {
                        if (currentRoute != Screen.About.route) {
                            navController.navigate(Screen.About.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = androidx.compose.ui.Modifier.padding(paddingValues)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onEditCategory = { category ->
                        navController.navigate("edit_category/${category.id}")
                    }
                )
            }
            
            composable(Screen.About.route) {
                AboutScreen()
            }
            
            composable(
                route = Screen.EditCategory.route,
                arguments = listOf(
                    androidx.navigation.NavType.IntType.let { androidx.navigation.navArgument("categoryId") { type = it } }
                )
            ) { backStackEntry ->
                val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: return@composable
                val category = viewModel.categories.value.find { it.id == categoryId }
                
                category?.let { cat ->
                    EditCategoryScreen(
                        category = cat,
                        viewModel = viewModel,
                        onNavigateBack = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}
