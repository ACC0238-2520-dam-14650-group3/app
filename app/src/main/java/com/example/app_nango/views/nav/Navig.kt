package com.example.app_nango.views.nav

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.app_nango.viewmodel.PostViewModel
import com.example.app_nango.views.*
import com.example.app_nango.viewmodel.ProfileViewModel
import com.example.app_nango.viewmodel.RoutesViewModel

@Composable
fun Navig(viewModel: PostViewModel, profileViewModel: ProfileViewModel, context: Context,routesViewModel: RoutesViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "inicio") {

        composable("inicio") { Inicio(navController) }
        composable("registro") { Registro(navController) }
        composable("login") { Login(navController) }
        composable("profileVerification") { ProfileVerification(navController, profileViewModel) }
        composable("home") { Home(navController) }
        composable("userProfile") { UserProfile(navController, profileViewModel) }

        composable("routesForm") { RoutesFormScreen(navController, routesViewModel) }
        composable("routesList") { RoutesListScreen(navController, routesViewModel) }

        // Account Settings Screens
        composable("myProfile") { MyProfile(navController, profileViewModel) }
        composable("notifications") { Notifications(navController, context) }
        composable("changePassword") { ChangePassword(navController) }
        composable("language") { Language(navController, context) }
        composable("support") { Support(navController) }
    }
}