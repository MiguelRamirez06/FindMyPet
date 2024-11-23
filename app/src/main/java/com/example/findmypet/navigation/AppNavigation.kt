package com.example.findmypet.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.findmypet.network.models.User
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
import kotlinx.serialization.json.Json

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.SplashScreen.route) {
        composable(route = AppScreens.ForgottenPassword.route) {
            ForgottenPasswordScreen(navController)
        }
        composable(route = AppScreens.Login.route) {
            LoginScreen(navController)
        }
        composable(route = AppScreens.MainScreen.route) {
            MainScreen(navController)
        }
        composable(route = AppScreens.SplashScreen.route) {
            SplashScreen(navController)
        }
        composable(route = AppScreens.HomeScreen.route + "/{user}", arguments = listOf(navArgument(name = "user") { type = NavType.StringType })) { backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("user") ?: ""
            val user = Json.decodeFromString<User>(userJson)
            HomeScreen(Modifier.fillMaxSize(), navController, user)
        }
        composable(route = AppScreens.UserRegister.route) {
            UserRegisterScreen(navController)
        }
        composable(route = AppScreens.PetRegister.route + "/{nameOwner}/{firstLastnameOwner}/{secondLastnameOwner}/{emailOwner}/{addressOwner}/{phoneOwner}/{passwordOwner}",
            arguments = listOf(
                navArgument(name = "nameOwner") {
                    type = NavType.StringType
                },
                navArgument(name = "firstLastnameOwner") {
                    type = NavType.StringType
                },
                navArgument(name = "secondLastnameOwner") {
                    type = NavType.StringType
                },
                navArgument(name = "emailOwner") {
                    type = NavType.StringType
                },
                navArgument(name = "addressOwner") {
                    type = NavType.StringType
                },
                navArgument(name = "phoneOwner") {
                    type = NavType.StringType
                },
                navArgument(name = "passwordOwner") {
                    type = NavType.StringType
                },
            )
        ) { backStackEntry ->
            val nameOwner = backStackEntry.arguments?.getString("nameOwner")
            val firstLastnameOwner = backStackEntry.arguments?.getString("firstLastnameOwner")
            val secondLastnameOwner = backStackEntry.arguments?.getString("secondLastnameOwner")
            val emailOwner = backStackEntry.arguments?.getString("emailOwner")
            val addressOwner = backStackEntry.arguments?.getString("addressOwner")
            val phoneOwner = backStackEntry.arguments?.getString("phoneOwner")
            val passwordOwner = backStackEntry.arguments?.getString("passwordOwner")

            PetRegisterScreen(
                navController,
                nameOwner ?: "",
                firstLastnameOwner ?: "",
                secondLastnameOwner ?: "",
                emailOwner ?: "",
                addressOwner ?: "",
                phoneOwner ?: "",
                passwordOwner ?: ""
            )
        }
        composable(route = AppScreens.EditProfile.route + "/{user}", arguments = listOf(navArgument(name = "user") { type = NavType.StringType })){ backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("user") ?: ""
            val user = Json.decodeFromString<User>(userJson)
            EditProfileScreen(navController, user)
        }
        composable(route = AppScreens.EditPetScreen.route + "/{user}", arguments = listOf(navArgument(name = "user") { type = NavType.StringType })){ backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("user") ?: ""
            val user = Json.decodeFromString<User>(userJson)
            EditPetScreen(navController, user)
        }
        composable(route = AppScreens.PetScreen.route + "/{user}", arguments = listOf(navArgument(name = "user") { type = NavType.StringType })){ backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("user") ?: ""
            val user = Json.decodeFromString<User>(userJson)
            PetScreen(navController, user)
        }
        composable(route = AppScreens.PostsScreen.route + "/{user}", arguments = listOf(navArgument(name = "user") { type = NavType.StringType })) { backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("user") ?: ""
            val user = Json.decodeFromString<User>(userJson)
            PostsScreen(navController, user)
        }
        composable(route = AppScreens.Profile.route + "/{user}", arguments = listOf(navArgument(name = "user") { type = NavType.StringType })){ backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("user") ?: ""
            val user = Json.decodeFromString<User>(userJson)
            Profile(navController, user)
        }
        composable(route = AppScreens.InfoScreen.route) {
            InfoScreen(navController)
        }
        composable(route = AppScreens.AddPetScreen.route + "/{user}", arguments = listOf(navArgument(name = "user") { type = NavType.StringType })){ backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("user") ?: ""
            val user = Json.decodeFromString<User>(userJson)
            AddPetScreen(navController, user)
        }
        composable(route = AppScreens.QRScreen.route + "/{user}/{idCrypt}/{petName}", arguments = listOf(navArgument(name = "user") { type = NavType.StringType })){ backStackEntry ->
            val userJson = backStackEntry.arguments?.getString("user") ?: ""
            val idCrypt = backStackEntry.arguments?.getString("idCrypt") ?: ""
            val petName = backStackEntry.arguments?.getString("petName") ?: ""
            val user = Json.decodeFromString<User>(userJson)
            QRScreen(navController, user, idCrypt, petName)
        }
        composable(route = AppScreens.MyPostsScreen.route) {
            MyPostsScreen(navController)
        }
    }
}