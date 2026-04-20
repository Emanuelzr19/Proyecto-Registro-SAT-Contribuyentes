package com.manez.elsat2.ui.navigation

sealed class Screen(val route: String) {
    data object ContribuyenteList : Screen("contribuyente_list")
    data object ContribuyenteForm : Screen("contribuyente_form?id={id}") {
        fun createRoute(id: Long = 0) = "contribuyente_form?id=$id"
    }
    data object ContribuyenteDetail : Screen("contribuyente_detail/{id}") {
        fun createRoute(id: Long) = "contribuyente_detail/$id"
    }
}
