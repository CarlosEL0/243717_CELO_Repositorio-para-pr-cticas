package com.carlose.a3vistastest.navegation

sealed class AppScreens(val route: String) {
    object Content : AppScreens("Botones")
    object Formulari : AppScreens("Formulari")
    object ColorPage : AppScreens("ColorPage")
}