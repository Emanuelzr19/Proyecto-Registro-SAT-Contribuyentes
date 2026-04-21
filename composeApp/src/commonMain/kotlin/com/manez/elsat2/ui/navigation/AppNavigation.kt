package com.manez.elsat2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.manez.elsat2.ui.screens.ContribuyenteDetailScreen
import com.manez.elsat2.ui.screens.ContribuyenteFormScreen
import com.manez.elsat2.ui.screens.ContribuyenteListScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = ContribuyenteList
    ) {
        composable<ContribuyenteList> {
            ContribuyenteListScreen(
                onNavigateToAdd = {
                    navController.navigate(ContribuyenteForm)
                },
                onNavigateToDetail = { id ->
                    navController.navigate(ContribuyenteDetail(id))
                }
            )
        }

        composable<ContribuyenteForm> {
            ContribuyenteFormScreen(
                contribuyenteId = 0L,
                onNavigateBack = { navController.popBackStack() },
                onSaveSuccess = { navController.popBackStack() }
            )
        }

        composable<ContribuyenteFormEdit> { backStackEntry ->
            val route = backStackEntry.toRoute<ContribuyenteFormEdit>()
            ContribuyenteFormScreen(
                contribuyenteId = route.id,
                onNavigateBack = { navController.popBackStack() },
                onSaveSuccess = { navController.popBackStack() }
            )
        }

        composable<ContribuyenteDetail> { backStackEntry ->
            val route = backStackEntry.toRoute<ContribuyenteDetail>()
            ContribuyenteDetailScreen(
                contribuyenteId = route.id,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEdit = {
                    navController.navigate(ContribuyenteFormEdit(route.id))
                },
                onDeleteSuccess = { navController.popBackStack() }
            )
        }
    }
}