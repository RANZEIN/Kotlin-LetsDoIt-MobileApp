package com.example.letsdoit_tugasbesar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.letsdoit_tugasbesar.data.repository.TaskRepository
import com.example.letsdoit_tugasbesar.navigation.NavGraph
import com.example.letsdoit_tugasbesar.navigation.Screen
import com.example.letsdoit_tugasbesar.ui.theme.LetsDoItTheme
import com.example.letsdoit_tugasbesar.ui.viewmodel.LoginViewModel
import com.example.letsdoit_tugasbesar.ui.viewmodel.TaskViewModel
import com.example.letsdoit_tugasbesar.util.PreferencesHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val preferencesHelper = PreferencesHelper(this)
        val taskRepository = TaskRepository()
        
        setContent {
            LetsDoItTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val loginViewModel: LoginViewModel = viewModel {
                        LoginViewModel(preferencesHelper)
                    }
                    val taskViewModel: TaskViewModel = viewModel {
                        TaskViewModel(taskRepository)
                    }
                    
                    val startDestination = if (preferencesHelper.isLoggedIn()) {
                        Screen.Home.route
                    } else {
                        Screen.Splash.route
                    }
                    
                    NavGraph(
                        navController = navController,
                        loginViewModel = loginViewModel,
                        taskViewModel = taskViewModel,
                        preferencesHelper = preferencesHelper,
                        startDestination = startDestination
                    )
                }
            }
        }
    }
}