package com.attock.customer.ui.screens.navigationscreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.attock.customer.data.viewmodel.MainViewModel
import com.attock.customer.route.sidenavigationscreens.SideNavigationHost
import com.attock.customer.route.sidenavigationscreens.screensInHomeFromBottomNav
import com.attock.customer.ui.componts.BackPressHandler
import com.attock.customer.ui.componts.sidenavigation.BottomBar
import com.attock.customer.ui.componts.sidenavigation.BottomBarNewDesign
import com.attock.customer.ui.componts.sidenavigation.Drawer
import com.attock.customer.ui.componts.sidenavigation.TopBar
import kotlinx.coroutines.launch


@Composable
fun NavigationScreen() {
    val viewModel: MainViewModel = viewModel()
    val navController = rememberNavController()
    val scaffoldState = rememberScaffoldState()
    val scope = rememberCoroutineScope()
    //  val currentScreen by viewModel.currentScreen.observeAsState()


//    BackPressHandler {
//        scope.launch {
//            if (scaffoldState.drawerState.isOpen) {
//                scaffoldState.drawerState.close()
//            }
//        }
//    }


    val topBar: @Composable () -> Unit = {
        TopBar(
            title = "",
            buttonIcon = Icons.Filled.Menu,
            onButtonClicked = {
                scope.launch {
                    scaffoldState.drawerState.open()
                }
            }
        )
    }
//    if (currentScreen == Screens.DrawerScreens.MyProfile) {
//        topBar = {
//            TopBar(
//                title = Screens.DrawerScreens.MyProfile.title,
//                buttonIcon = Icons.Filled.ArrowBack,
//                onButtonClicked = {
//                    navController.popBackStack()
//                }
//            )
//        }
//    }

    val bottomBar: @Composable () -> Unit = {
//        if (currentScreen == Screens.DrawerScreens.Home || currentScreen is Screens.HomeScreens) {
//
//        }
        BottomBarNewDesign(
            navController = navController,
            screens = screensInHomeFromBottomNav
        )
    }

    androidx.compose.material.Scaffold(
        topBar = {
            topBar()
        },
        bottomBar = {
            bottomBar()
        },
        scaffoldState = scaffoldState,
        drawerContent = {
            Drawer { route ->
                scope.launch {
                    scaffoldState.drawerState.close()
                }
                navController.navigate(route) {
                    popUpTo = navController.graph.startDestinationId
                    launchSingleTop = true
                }
            }
        },
        drawerGesturesEnabled = scaffoldState.drawerState.isOpen,
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)  // Apply the scaffold padding here
        ) {
            // Your screen content goes here
            SideNavigationHost(navController = navController, viewModel = viewModel)
        }
    }
}


