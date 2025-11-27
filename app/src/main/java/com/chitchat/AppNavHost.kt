package com.chitchat

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.chitchat.presentaion.HomeScreen
import com.chitchat.presentaion.SignInScreen
import com.chitchat.presentaion.SignUpScreen
import com.chitchat.presentaion.firebase_auth.FirebaseAuthViewModel

const val ROUTE_LOGIN = "ROUTE_LOGIN"
const val ROUTE_SiGNUP = "ROUTE_SiGNUP"
const val ROUTE_HOME = "ROUTE_HOME"

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    viewModel: FirebaseAuthViewModel,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_LOGIN
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_LOGIN) {
            SignInScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
        composable(ROUTE_SiGNUP) {
            SignUpScreen(
                viewModel = viewModel,
                navController = navController
            )
        }
        composable(ROUTE_HOME) {
            HomeScreen(
                logOut = {
                    viewModel.logout()
                    navController.navigate(ROUTE_LOGIN){
                        popUpTo(ROUTE_HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}