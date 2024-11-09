package com.example.findmypet.navigation

sealed class AppScreens(val route: String){
    object MainScreen: AppScreens("main_screen")
    object SplashScreen: AppScreens("splash_screen")
    object ForgottenPassword: AppScreens("forgottenPassword_screen")
    object Login: AppScreens("login_screen")
    object HomeScreen: AppScreens("home_screen")
    object UserRegister: AppScreens("userRegister_screen")
    object PetRegister: AppScreens("petRegister_screen")
    object PostsScreen: AppScreens("posts_screen")
    object Profile: AppScreens("profile_screen")
    object EditProfile: AppScreens("editProfile_screen")
    object PetScreen: AppScreens("pet_screen")
    object EditPetScreen: AppScreens("petEdit_screen")
    object InfoScreen: AppScreens("info_screen")
    object AddPetScreen: AppScreens("addPet_screen")
    object QRScreen: AppScreens("qr_screen")
    object MyPostsScreen: AppScreens("myPosts_screen")
}
