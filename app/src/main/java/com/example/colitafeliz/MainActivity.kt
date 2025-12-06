package com.example.colitafeliz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.colitafeliz.ui.dog_details.DogDetailsScreen
import com.example.colitafeliz.ui.dog_list.DogListScreen
import com.example.colitafeliz.ui.home.HomeScreen
import com.example.colitafeliz.ui.login.LoginScreen
import com.example.colitafeliz.ui.register_dog.RegisterDogScreen
import com.example.colitafeliz.ui.theme.ColitaFelizTheme
import com.example.colitafeliz.ui.theme.PatternedBackground
import com.example.colitafeliz.util.Routes

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColitaFelizTheme {
                val nav = rememberNavController()
                val backStackEntry = nav.currentBackStackEntryAsState().value
                val currentRoute = backStackEntry?.destination?.route
                val topLevel = setOf(Routes.Login, Routes.Home)
                val snackbarHostState = remember { SnackbarHostState() }
                PatternedBackground {
                    Scaffold(
                        containerColor = Color.Transparent,
                        topBar = {
                            val hideTopBar = setOf(Routes.Login, Routes.DogDetails)
                            if (!hideTopBar.contains(currentRoute)) {
                                TopAppBar(
                                    title = { Text(if (currentRoute == Routes.Home || currentRoute == Routes.DogList || currentRoute == Routes.RegisterDog) "" else "COLITA FELIZ") },
                                    navigationIcon = {
                                        val showBack = currentRoute != null && !topLevel.contains(currentRoute) &&
                                                nav.previousBackStackEntry != null
                                        if (showBack) {
                                            IconButton(onClick = { nav.popBackStack() }) {
                                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                                            }
                                        }
                                    }
                                )
                            }
                        },
                        snackbarHost = { SnackbarHost(snackbarHostState) }
                    ) { padding ->
                        NavHost(
                            navController = nav,
                            startDestination = Routes.Login,
                            modifier = Modifier.padding(padding)
                        ) {
                            composable(Routes.Login) { LoginScreen(nav) }
                            composable(Routes.Home) { HomeScreen(nav) }
                            composable(Routes.RegisterDog) { RegisterDogScreen(nav) }
                            composable(Routes.DogList) { DogListScreen(nav) }
                            composable(
                                route = Routes.DogDetails,
                                arguments = listOf(navArgument("dogId") { type = NavType.StringType })
                            ) { backStackEntry ->
                                val dogId = backStackEntry.arguments?.getString("dogId") ?: return@composable
                                DogDetailsScreen(dogId, nav)
                            }
                        }
                    }
                }
            }
        }
    }
}
