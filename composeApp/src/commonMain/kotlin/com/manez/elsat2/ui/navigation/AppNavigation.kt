package com.manez.elsat2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.compose.composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.navArgument
import com.manez.elsat2.ui.screens.ContribuyenteDetailScreen
import com.manez.elsat2.ui.screens.ContribuyenteFormScreen
import com.manez.elsat2.ui.screens.ContribuyenteListScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ContribuyenteList.route
    ) {
        composable(Screen.ContribuyenteList.route) {
            ContribuyenteListScreen(
                onNavigateToAdd = { navController.navigate(Screen.ContribuyenteForm.createRoute()) },
                onNavigateToDetail = { id -> navController.navigate(Screen.ContribuyenteDetail.createRoute(id)) }
            )
        }

        composable(
            route = Screen.ContribuyenteForm.route,
            arguments = listOf(navArgument("id") {
                type = NavType.LongType
                defaultValue = 0L
            })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L

            ContribuyenteFormScreen(
                contribuyenteId = id,
                onNavigateBack = { navController.popBackStack() },
                onSaveSuccess = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.ContribuyenteDetail.route,
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getLong("id") ?: 0L
            ContribuyenteDetailScreen(
                contribuyenteId = id,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEdit = { navController.navigate(Screen.ContribuyenteForm.createRoute(id)) },
                onDeleteSuccess = { navController.popBackStack() }
            )
        }
    }
}
