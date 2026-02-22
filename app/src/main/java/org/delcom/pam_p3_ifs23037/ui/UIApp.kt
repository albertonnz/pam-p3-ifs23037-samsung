package org.delcom.pam_p3_ifs23037.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.delcom.pam_p3_ifs23037.helper.ConstHelper
import org.delcom.pam_p3_ifs23037.ui.screens.HomeScreen
import org.delcom.pam_p3_ifs23037.ui.screens.ProfileScreen
import org.delcom.pam_p3_ifs23037.ui.screens.ProductsScreen
import org.delcom.pam_p3_ifs23037.ui.screens.ProductDetailScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun UIApp(
    navController: NavHostController = rememberNavController(),
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background
    ) { _ ->

        NavHost(
            navController = navController,
            startDestination = ConstHelper.RouteNames.Home.path,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {

            // 🔹 Home
            composable(ConstHelper.RouteNames.Home.path) {
                HomeScreen(navController)
            }

            // 🔹 Products
            composable(ConstHelper.RouteNames.Products.path) {
                ProductsScreen(navController)
            }

            // 🔹 Profile
            composable(ConstHelper.RouteNames.Profile.path) {
                ProfileScreen(navController)
            }

            // 🔹 Product Detail
            composable(
                route = ConstHelper.RouteNames.ProductDetail.path,
                arguments = listOf(
                    navArgument("name") { type = NavType.StringType }
                )
            ) { backStackEntry ->

                val productName =
                    backStackEntry.arguments?.getString("name") ?: ""

                ProductDetailScreen(
                    navController = navController,
                    productName = productName
                )
            }
        }
    }
}