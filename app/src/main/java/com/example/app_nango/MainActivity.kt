package com.example.app_nango
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.app_nango.ui.theme.App_NangoTheme
import com.example.app_nango.viewmodel.PostViewModel
import com.example.app_nango.viewmodel.ProfileViewModel
import com.example.app_nango.viewmodel.RequestViewModel
import com.example.app_nango.viewmodel.RoutesViewModel
import com.example.app_nango.views.nav.Navig
import kotlin.getValue

class MainActivity : ComponentActivity() {

    val viewModel by viewModels <PostViewModel>()
    val profileViewModel by viewModels<ProfileViewModel>()

    val routesViewModel by viewModels<RoutesViewModel>()

    val requestViewModel by viewModels<RequestViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App_NangoTheme {

                Navig(viewModel,profileViewModel,this, routesViewModel,requestViewModel)

            }
        }
    }
}
