package com.example.findmypet.navigation

sealed class AppScreens(val route: String){
    object MainScreen: AppScreens("main_screen")
    object SplashScreen: AppScreens("splash_screen")
    object ForgottenPassword: AppScreens("forgottenPassword_screen")
    object Login: AppScreens("login_screen")
    object FeedScreen: AppScreens("feed_screen")
    object ProfileEditScreen: AppScreens("profile_edit_screen")
}
