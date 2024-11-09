package com.example.findmypet.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.findmypet.screens.AddPetScreen
import com.example.findmypet.screens.EditPetScreen
import com.example.findmypet.screens.EditProfileScreen
import com.example.findmypet.screens.ForgottenPasswordScreen
import com.example.findmypet.screens.HomeScreen
import com.example.findmypet.screens.InfoScreen
import com.example.findmypet.screens.LoginScreen
import com.example.findmypet.screens.MainScreen
import com.example.findmypet.screens.MyPostsScreen
import com.example.findmypet.screens.PetRegisterScreen
import com.example.findmypet.screens.PetScreen
import com.example.findmypet.screens.PostsScreen
import com.example.findmypet.screens.Profile
import com.example.findmypet.screens.QRScreen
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
        composable(route = AppScreens.HomeScreen.route){
            HomeScreen(Modifier.fillMaxSize() , navController)
        }
        composable(route = AppScreens.UserRegister.route){
            UserRegisterScreen(navController)
        }
        composable(route = AppScreens.PetRegister.route){
            PetRegisterScreen(navController)
        }
        composable(route = AppScreens.EditProfile.route){
            EditProfileScreen(navController)
        }
        composable(route = AppScreens.EditPetScreen.route){
            EditPetScreen(navController)
        }
        composable(route = AppScreens.PetScreen.route){
            PetScreen(navController)
        }
        composable(route = AppScreens.PostsScreen.route){
            PostsScreen(navController)
        }
        composable(route = AppScreens.Profile.route){
            Profile(navController)
        }
        composable(route = AppScreens.InfoScreen.route){
            InfoScreen(navController)
        }
        composable(route = AppScreens.AddPetScreen.route){
            AddPetScreen(navController)
        }
        composable(route = AppScreens.QRScreen.route){
            QRScreen(navController)
        }
        composable(route = AppScreens.MyPostsScreen.route){
            MyPostsScreen(navController)
        }
    }
}