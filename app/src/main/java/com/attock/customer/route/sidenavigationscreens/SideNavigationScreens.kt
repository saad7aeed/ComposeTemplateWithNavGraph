package com.attock.customer.route.sidenavigationscreens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector
import com.attock.customer.R
import com.attock.customer.route.Graph.FAVORITE
import com.attock.customer.route.Graph.HOME
import com.attock.customer.route.Graph.LOGOUT
import com.attock.customer.route.Graph.NEAR_BY
import com.attock.customer.route.Graph.PROFILE
import com.attock.customer.route.Graph.RESERVED
import com.attock.customer.route.Graph.SAVED

sealed class SideNavigationScreens(val route: String, val title: String) {
    sealed class SideDrawerScreens(
        route: String,
        val icon: Int,
        title: String
    ) : SideNavigationScreens(route, title) {
        object Home : SideDrawerScreens(HOME, R.drawable.ic_profile, "Home")
        object MyProfile :
            SideDrawerScreens(PROFILE, R.drawable.ic_records, "My Profile")

        //   object QRCode : DrawerScreens("qr-code", R.drawable.ic_profile_dark, "QR Code")
        object Logout : SideDrawerScreens(LOGOUT, R.drawable.ic_results, "Logout")

    }
}



val screensFromDrawer = listOf(
    SideNavigationScreens.SideDrawerScreens.Home,
    SideNavigationScreens.SideDrawerScreens.MyProfile,
    SideNavigationScreens.SideDrawerScreens.Logout
)


