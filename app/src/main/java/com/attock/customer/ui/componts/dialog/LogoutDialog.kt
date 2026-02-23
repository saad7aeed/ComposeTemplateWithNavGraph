package com.attock.customer.ui.componts.dialog

import androidx.compose.material.AlertDialog
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.attock.customer.R
import com.attock.customer.common.theme.colorGray
import com.attock.customer.common.theme.colorGreen
import com.attock.customer.common.theme.colorWhite

@Composable
fun LogoutDialog() {
    val context = LocalContext.current
    val openDialog = remember { mutableStateOf(true) }

    if (openDialog.value) {
        AlertDialog(
            onDismissRequest = { openDialog.value = false },

            title = { Text(text = stringResource(id = R.string.logout), color = colorGray) },
            text = { Text(stringResource(id = R.string.wouldyouliketologout), color = colorGray) },
            confirmButton = {
                TextButton(
                    onClick = {
                        openDialog.value = false
                    }
                ) {
                    Text(stringResource(id = R.string.logoutok), color = colorGreen)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        openDialog.value = false

                    }
                ) {
                    Text(stringResource(id = R.string.cancel), color = colorGray)
                }
            },
            backgroundColor = colorWhite,
            contentColor = colorGray
        )
    }
}