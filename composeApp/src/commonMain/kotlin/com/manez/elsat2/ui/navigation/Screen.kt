package com.manez.elsat2.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object ContribuyenteList

@Serializable
data object ContribuyenteForm

@Serializable
data class ContribuyenteFormEdit(val id: Long)

@Serializable
data class ContribuyenteDetail(val id: Long)
