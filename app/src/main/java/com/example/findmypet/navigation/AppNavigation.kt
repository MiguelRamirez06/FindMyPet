package com.example.findmypet.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.findmypet.screens.ForgottenPasswordScreen
import com.example.findmypet.screens.LoginScreen
import com.example.findmypet.screens.UserRegisterScreen
import com.example.findmypet.screens.PetRegisterScreen
import com.example.findmypet.screens.MainScreen
import com.example.findmypet.screens.SplashScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.SplashScreen.route){
        composable(route = AppScreens.ForgottenPassword.route){
            ForgottenPasswordScreen(navController)
        }
        composable(route = AppScreens.Login.route){
            LoginScreen(navController)
        }
        composable(route = AppScreens.MainScreen.route){
            MainScreen(navController)
        }
        composable(route = AppScreens.SplashScreen.route){
            SplashScreen(navController)
        }
        composable(route = AppScreens.UserRegister.route){
            UserRegisterScreen(navController)
        }
        composable(route = AppScreens.PetRegister.route){
            PetRegisterScreen(navController)
        }
    }
}