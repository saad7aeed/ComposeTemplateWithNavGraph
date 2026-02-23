package com.attock.customer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.compose.rememberNavController
import com.attock.customer.common.theme.WooxAppTheme
import com.attock.customer.route.Navigation
import com.attock.customer.ui.componts.LocalBackPressedDispatcher
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WooxAppTheme {
                Surface(color = MaterialTheme.colors.background) {
                    val navController = rememberNavController()
                    //Navigation(navController)
                    CompositionLocalProvider(
                        LocalBackPressedDispatcher provides onBackPressedDispatcher
                    ) {
                        Navigation(navController)
                    }
                }
            }
        }
    }
}