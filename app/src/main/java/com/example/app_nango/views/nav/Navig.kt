package com.example.app_nango.views.nav

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.app_nango.R
import com.example.app_nango.viewmodel.PostViewModel
import com.example.app_nango.views.*
import com.example.app_nango.viewmodel.ProfileViewModel
import com.example.app_nango.viewmodel.RequestViewModel
import com.example.app_nango.viewmodel.RoutesViewModel
import java.net.URLDecoder
import java.nio.charset.StandardCharsets


@Composable
fun Navig(viewModel: PostViewModel, profileViewModel: ProfileViewModel,
          context: Context,
          routesViewModel: RoutesViewModel,
          requestsViewModel: RequestViewModel
          ) {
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

        //New - Kevin
        composable("plan") { Plan(navController) }
        composable("checkout/{title}/{price}/{frequency}") { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title") ?: ""
            val price = backStackEntry.arguments?.getString("price") ?: ""
            val frequency = backStackEntry.arguments?.getString("frequency") ?: ""
            CheckoutPlan(navController, title, price, frequency)
        }
        composable("requests") { RequestsScreen(navController, requestsViewModel) }
        composable("chatListScreen") { ChatListScreen(navController) }

        composable(
            route = "chatScreen/{passengerName}/{profileImage}",
            arguments = listOf(
                navArgument("passengerName") { type = NavType.StringType },
                navArgument("profileImage") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val encodedName = backStackEntry.arguments?.getString("passengerName") ?: ""
            val passengerName = URLDecoder.decode(encodedName, StandardCharsets.UTF_8.toString())
            val profileImage = backStackEntry.arguments?.getInt("profileImage") ?: R.drawable.user1
            ChatScreen(navController, passengerName, profileImage)
        }
        composable("commentsScreen") { CommentsScreen(navController) }

        composable("historyScreen") { HistoryScreen(navController) }


        composable("myProfile") { MyProfile(navController, profileViewModel) }
        composable("notifications") { Notifications(navController, context) }
        composable("changePassword") { ChangePassword(navController) }
        composable("language") { Language(navController, context) }
        composable("support") { Support(navController) }
    }
}