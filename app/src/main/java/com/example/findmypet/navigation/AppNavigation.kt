package com.example.findmypet.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.findmypet.screens.ForgottenPasswordScreen
import com.example.findmypet.screens.HomeScreen
import com.example.findmypet.screens.LoginScreen
import com.example.findmypet.screens.MainScreen
import com.example.findmypet.screens.PetRegisterScreen
import com.example.findmypet.screens.ProfileEdit
import com.example.findmypet.screens.SplashScreen
import com.example.findmypet.screens.UserRegisterScreen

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
        composable(route = AppScreens.FeedScreen.route){
            HomeScreen(Modifier.fillMaxSize() , navController)
        }
        composable(route = AppScreens.UserRegister.route){
            UserRegisterScreen(navController)
        }
        composable(route = AppScreens.PetRegister.route){
            PetRegisterScreen(navController)
        }
        composable(route = AppScreens.ProfileEdit.route){
            ProfileEdit(navController)
        }
    }
}