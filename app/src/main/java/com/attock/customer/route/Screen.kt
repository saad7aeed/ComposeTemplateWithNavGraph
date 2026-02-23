package com.attock.customer.route

import com.attock.customer.route.Graph.HOME
import com.attock.customer.route.Graph.LOGIN
import com.attock.customer.route.Graph.SPLASH
import com.attock.customer.route.Graph.WELCOME

sealed class Screen(val route: String) {
    object SplashScreen : Screen(SPLASH)
    object LoginScreen : Screen(LOGIN)
    object WelcomeScreen : Screen(WELCOME)
    object HomeScreen: Screen(HOME)
}
