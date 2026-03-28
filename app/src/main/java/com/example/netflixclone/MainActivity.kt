package com.example.netflixclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.auth.ui.screen.AuthScreen
import com.example.core.navigation.Route
import com.example.netflixclone.feature.dashboard.screen.ui.DashboardScreen
import com.example.netflixclone.ui.theme.NetflixCloneTheme
import com.example.netflixclone.viewmodel.SessionViewModel
import com.example.onboarding.screen.OnBoardScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel : SessionViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NetflixCloneTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val isLoggedIn = viewModel.isLoggedIn.collectAsState()
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = if (isLoggedIn.value)Route.Dashboard else Route.Onboarding,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable<Route.Onboarding> {
                            OnBoardScreen(navigation = {
                                navController.navigate(Route.Auth)
                            })
                        }
                        composable<Route.Auth> {
                            AuthScreen{
                                viewModel.setLoginStatus(true)
                                navController.navigate(Route.Dashboard)
                            }
                        }
                        composable<Route.Dashboard> {
                            DashboardScreen()
                        }
                    }
                }
            }
        }
    }
}