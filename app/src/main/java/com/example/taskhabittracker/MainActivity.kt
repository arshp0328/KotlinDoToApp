package com.example.taskhabittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.taskhabittracker.ui.navigation.BottomDestination
import com.example.taskhabittracker.ui.theme.TaskHabitTheme

class MainActivity : ComponentActivity() {

    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var darkMode by remember { mutableStateOf(false) }

            TaskHabitTheme(darkTheme = darkMode) {
                val navController = rememberNavController()

                val destinations = listOf(
                    BottomDestination.TODAY,
                    BottomDestination.ALL,
                    BottomDestination.SETTINGS
                )

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            val currentRoute =
                                navController.currentBackStackEntryAsState().value?.destination?.route
                            destinations.forEach { dest ->
                                val icon: ImageVector = when (dest) {
                                    BottomDestination.TODAY -> Icons.Filled.CheckCircle
                                    BottomDestination.ALL -> Icons.Filled.List
                                    BottomDestination.SETTINGS -> Icons.Filled.Settings
                                }
                                NavigationBarItem(
                                    selected = currentRoute == dest.route,
                                    onClick = {
                                        navController.navigate(dest.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = { Icon(icon, contentDescription = dest.label) },
                                    label = { Text(dest.label) }
                                )
                            }
                        }
                    }
                ) { innerPadding: PaddingValues ->
                    NavHost(
                        navController = navController,
                        startDestination = BottomDestination.TODAY.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(BottomDestination.TODAY.route) {
                            HomeScreen(
                                viewModel = taskViewModel,
                                onAddTaskClick = { navController.navigate("edit") }
                            )
                        }
                        composable(BottomDestination.ALL.route) {
                            AllTasksScreen(viewModel = taskViewModel)
                        }
                        composable("edit") {
                            EditTaskScreen(
                                viewModel = taskViewModel,
                                onDone = { navController.popBackStack() }
                            )
                        }
                        composable(BottomDestination.SETTINGS.route) {
                            SettingsScreen(
                                darkMode = darkMode,
                                onToggleDarkMode = { darkMode = !darkMode }
                            )
                        }
                    }
                }
            }
        }
    }
}
