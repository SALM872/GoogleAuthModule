package com.googleauth.module.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.googleauth.module.ui.HomeScreen
import com.googleauth.module.ui.LoginScreen
import com.googleauth.module.ui.SplashScreen
import com.googleauth.module.viewmodel.AuthViewModel

@Composable
fun AppNavGraph(
    authViewModel: AuthViewModel,

) {

    val navController =
        rememberNavController()

    val user by authViewModel.user.collectAsState()

    val isLoading by authViewModel.isLoading.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {

        composable(
            Routes.LOGIN
        ) {

            LoginScreen(

                isLoading = isLoading,

                onLoginClick = {

                    authViewModel.signIn()

                }

            )

            LaunchedEffect(user) {

                if (user != null) {

                    navController.navigate(
                        Routes.HOME
                    ) {
                        popUpTo(
                            Routes.LOGIN
                        ) {
                            inclusive = true
                        }
                    }

                }
            }
        }

        composable(
            Routes.HOME
        ) {

            val currentUser = user

            HomeScreen(

                userName =
                    currentUser?.name ?: "",

                userEmail =
                    currentUser?.email ?: "",

                onLogoutClick = {

                    authViewModel.signOut()

                    navController.navigate(
                        Routes.LOGIN
                    ) {

                        popUpTo(
                            Routes.HOME
                        ) {
                            inclusive = true
                        }

                    }

                }

            )

        }
        //..................................................
        composable(
            Routes.SPLASH
        ) {

            SplashScreen()

            LaunchedEffect(Unit) {

                kotlinx.coroutines.delay(1500)

                if (user != null) {

                    navController.navigate(
                        Routes.HOME
                    ) {
                        popUpTo(
                            Routes.SPLASH
                        ) {
                            inclusive = true
                        }
                    }

                } else {

                    navController.navigate(
                        Routes.LOGIN
                    ) {

                        popUpTo(
                            Routes.SPLASH
                        ) {
                            inclusive = true
                        }

                    }

                }

            }

        }

    }

}