package com.attock.customer.ui.screens.splashscreen

import androidx.compose.animation.core.EaseInOutElastic
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.attock.customer.common.utils.moveOnNewScreen
import com.attock.customer.route.Screen
import kotlinx.coroutines.delay
import com.attock.customer.R
import com.attock.customer.common.theme.colorBlack


@Composable
fun SplashScreen(
    navHostController: NavHostController
) {
    val context = LocalContext.current
    var scale by remember {
        mutableStateOf(0.dp)
    }
    val animateAble = animateDpAsState(
        targetValue = scale,
        animationSpec = tween(1000, 0, easing = EaseInOutElastic), label = ""
    )
    LaunchedEffect(key1 = true) {
        delay(3000L)
        navHostController.moveOnNewScreen(Screen.WelcomeScreen.route, true)
    }
    Column(
        modifier = Modifier.fillMaxSize().background(colorBlack),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "logo",
            modifier = Modifier
                .size(120.dp, 120.dp)
        )
    }
}


@Composable
@Preview
fun SplashScreenPreview() {
    val navController = rememberNavController()
    SplashScreen(navController)
}