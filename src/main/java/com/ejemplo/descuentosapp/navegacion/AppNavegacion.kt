package com.ejemplo.descuentosapp.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ejemplo.descuentosapp.pantallas.PantallaDetalle
import com.ejemplo.descuentosapp.pantallas.PantallaInicio

@Composable
fun AppNavegacion() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {

        composable("inicio") {
            PantallaInicio(
                onIrDetalle = { id ->
                    navController.navigate("detalle/$id")
                }
            )
        }

        composable(
            route = "detalle/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) {

            val id = it.arguments?.getInt("id") ?: 0

            PantallaDetalle(
                idDescuento = id,
                onVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}