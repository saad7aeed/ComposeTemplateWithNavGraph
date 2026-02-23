package com.attock.customer.common.theme

import androidx.compose.material.MaterialTheme
import androidx.compose.material.SnackbarDefaults
import androidx.compose.material.darkColors
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import com.google.accompanist.systemuicontroller.rememberSystemUiController

private val DarkColorPalette = darkColors(
    primary = colorBlack,
    background = labSectionColor,
    onBackground = colorWhiteAlternative,
    onPrimary = itemDispenserTab1
)

private val LightColorPalette = lightColors(
    primary = colorBlack,
    background = colorWhiteAlternative,
    onBackground = labSectionColor,
    onPrimary = itemDispenserTab1
)

@Composable
fun WooxAppTheme(darkTheme: Boolean = true, content: @Composable() () -> Unit) {
    val colors = if (darkTheme) {
        DarkColorPalette
    } else {
        LightColorPalette
    }

    MaterialTheme(
        colors = colors,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}

@Composable
fun updateStatusBarColor(color: Color = SnackbarDefaults.backgroundColor, iconDark: Boolean = false) {
    val systemUiController = rememberSystemUiController()
    SideEffect {
        systemUiController.setStatusBarColor(
            color = color,
            darkIcons = iconDark
        )
    }
}