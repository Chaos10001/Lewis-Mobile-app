package com.example.lewis.ui.screens.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lewis.ui.screens.auth.login.LoginScreen
import com.example.lewis.ui.screens.auth.login.LoginViewModel
import com.example.lewis.ui.screens.auth.signup.SignUpScreen
import com.example.lewis.ui.screens.auth.signup.SignupViewModel
import com.example.lewis.ui.screens.auth.signup.composables.OtpViewModel
import com.example.lewis.ui.screens.auth.signup.composables.SignUpOtp
import com.example.lewis.ui.screens.dashboard.DashboardScreen
import com.example.lewis.ui.screens.splashscreen.SplashScreen
import com.example.lewis.ui.screens.splashscreen.SplashViewModel

//Define your routes (destination)
sealed class Screen(val route: String){
    object Splash: Screen("splash")
    object Login: Screen("login")
    object SignUp: Screen("signup")
    object SignUpOtp: Screen("signup_otp")
    object Dashboard: Screen("dashboard")
}

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        //Splash Screen

        composable(Screen.Splash.route) {
            val splashViewModel = hiltViewModel<SplashViewModel>()
            SplashScreen(
                viewModel = splashViewModel,
                onGetStartedClick={
                    //navigate to SignUpScreen
                    navController.navigate(Screen.SignUp.route)
                },
                onLoginClick={
                    //navigate to LoginScreen
                    navController.navigate(Screen.Login.route)
                },
                checkTokenAndNavigate = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Login.route) {
            val loginViewModel = hiltViewModel<LoginViewModel>()
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess={
                    //navigate to Login
                    navController.navigate(Screen.Dashboard.route){
                        // Clear back stack so user can't go back to login
                        popUpTo(Screen.Splash.route) {
                            inclusive = true
                        }
                    }
                },
                onSignUpClick={
                    //navigate to SignUpScreen
                      navController.navigate(Screen.SignUp.route)
                }
            )
        }
        composable(Screen.SignUp.route) {
            val signUpViewModel = hiltViewModel<SignupViewModel>()
            SignUpScreen(
                viewModel = signUpViewModel,
                onSignUpSuccess = { email ->
                    // After successful sign up, navigate somewhere
                     navController.navigate("${Screen.SignUpOtp.route}/$email")
                },
                onLoginClick ={
                     // Navigate back to Login
                    navController.navigate(Screen.Login.route)
                },
                onBackClick = {
                    // Go back to previous screen
                    navController.popBackStack()
                }
            )
        }
        composable(
            route = "${Screen.SignUpOtp.route}/{email}",
            arguments = listOf(
                navArgument("email"){
                    type= NavType.StringType
                }
            )
        ) { backStackEntry ->
            val email= backStackEntry.arguments?.getString("email") ?: ""
            val otpViewModel = hiltViewModel<OtpViewModel>()
            SignUpOtp(
                viewModel = otpViewModel,
                email = email,
                onSignUpOtpSuccess = {
                    //After successful sign up
                     navController.navigate(Screen.Login.route)
                },

                onBackClick = {
                    // Go back to previous screen
                    navController.popBackStack()
                }
            )
        }
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                {
                    // Logout
                    navController.navigate(Screen.Login.route) {
                        // clear everything up to and including the dashboard
                        popUpTo(Screen.Dashboard.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

    }
}