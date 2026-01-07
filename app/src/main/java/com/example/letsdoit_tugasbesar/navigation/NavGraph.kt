package com.example.letsdoit_tugasbesar.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.letsdoit_tugasbesar.ui.screen.AddEditTaskScreen
import com.example.letsdoit_tugasbesar.ui.screen.DetailTaskScreen
import com.example.letsdoit_tugasbesar.ui.screen.HomeScreen
import com.example.letsdoit_tugasbesar.ui.screen.LoginScreen
import com.example.letsdoit_tugasbesar.ui.screen.ProfileScreen
import com.example.letsdoit_tugasbesar.ui.screen.SplashScreen
import com.example.letsdoit_tugasbesar.ui.viewmodel.LoginViewModel
import com.example.letsdoit_tugasbesar.ui.viewmodel.TaskViewModel
import com.example.letsdoit_tugasbesar.util.PreferencesHelper

// ========================
// Navigation Route
// ========================
sealed class Screen(val route: String) {

    object Splash : Screen("splash")

    object Login : Screen("login")

    object Home : Screen("home")

    object AddTask : Screen("add_task")

    object EditTask : Screen("edit_task/{taskId}") {
        fun createRoute(taskId: String): String = "edit_task/$taskId"
    }

    object DetailTask : Screen("detail_task/{taskId}") {
        fun createRoute(taskId: String): String = "detail_task/$taskId"
    }

    object Profile : Screen("profile")
}

// ========================
// NavGraph
// ========================
@Composable
fun NavGraph(
    navController: NavHostController,
    loginViewModel: LoginViewModel,
    taskViewModel: TaskViewModel,
    preferencesHelper: PreferencesHelper,
    startDestination: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        // -------- Splash --------
        composable(Screen.Splash.route) {
            SplashScreen(
                isLoggedIn = preferencesHelper.isLoggedIn(),
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // -------- Login --------
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // -------- Home --------
        composable(Screen.Home.route) {
            val userName = preferencesHelper.getUserName() ?: "Mahasiswa"

            HomeScreen(
                viewModel = taskViewModel,
                userName = userName,
                onNavigateToAddTask = {
                    navController.navigate(Screen.AddTask.route)
                },
                onNavigateToDetail = { taskId ->
                    navController.navigate(Screen.DetailTask.createRoute(taskId))
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }

        // -------- Add Task --------
        composable(Screen.AddTask.route) {
            AddEditTaskScreen(
                viewModel = taskViewModel,
                taskId = null,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // -------- Edit Task --------
        composable(
            route = Screen.EditTask.route,
            arguments = listOf(
                navArgument("taskId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""

            AddEditTaskScreen(
                viewModel = taskViewModel,
                taskId = taskId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // -------- Detail Task --------
        composable(
            route = Screen.DetailTask.route,
            arguments = listOf(
                navArgument("taskId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""

            DetailTaskScreen(
                viewModel = taskViewModel,
                taskId = taskId,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToEdit = {
                    navController.navigate(Screen.EditTask.createRoute(taskId))
                }
            )
        }

        // -------- Profile --------
        composable(Screen.Profile.route) {
            val userName = preferencesHelper.getUserName() ?: "Mahasiswa"
            val username = preferencesHelper.getUsername() ?: "student"

            ProfileScreen(
                userName = userName,
                username = username,
                viewModel = loginViewModel,
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Profile.route) { inclusive = true }
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
