package com.example.jetpackcompose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.jetpackcompose.ui.screens.HomeScreen
import com.example.jetpackcompose.ui.screens.ProductDetailScreen
import com.example.jetpackcompose.ui.screens.ProductListScreen

object Routes {
    const val HOME = "home"
    const val PRODUCT_LIST = "product_list"
    const val PRODUCT_DETAIL = "product_detail/{productId}"
}

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToProducts = {
                    navController.navigate(Routes.PRODUCT_LIST)
                }
            )
        }

        composable(Routes.PRODUCT_LIST) {
            ProductListScreen(
                navController = navController
            )
        }

        composable(
            route = Routes.PRODUCT_DETAIL,
            arguments = listOf(
                navArgument("productId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val productId = backStackEntry.arguments?.getInt("productId")

            ProductDetailScreen(
                navController = navController,
                productId = productId
            )
        }
    }
}