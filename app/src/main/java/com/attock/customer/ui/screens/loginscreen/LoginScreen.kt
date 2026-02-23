package com.attock.customer.ui.screens.loginscreen

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Checkbox
import androidx.compose.material.CheckboxDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.attock.customer.R
import com.attock.customer.common.Constants.USER_AUTHENTICATE
import com.attock.customer.common.theme.colorBlack
import com.attock.customer.common.theme.colorWhite
import com.attock.customer.common.theme.customTextLabelSmallStyle
import com.attock.customer.common.theme.dashboardColor
import com.attock.customer.common.theme.fonts
import com.attock.customer.common.utils.moveOnNewScreen
import com.attock.customer.route.Screen
import com.attock.customer.ui.componts.CustomButton
import com.attock.customer.ui.componts.Space

@Composable
fun LoginScreen(
    navHostController: NavHostController,
    viewModel: LoginViewModel = hiltViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.resetError()
    }

    var emailId by remember { mutableStateOf(TextFieldValue("")) }
    var password by remember { mutableStateOf(TextFieldValue("")) }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current
    val outlinedTextFieldColors = TextFieldDefaults.outlinedTextFieldColors(
        focusedBorderColor = Color.White,
        unfocusedBorderColor = Color.Gray,
        cursorColor = Color.White,
        textColor = Color.White,
        focusedLabelColor = Color.White,
        unfocusedLabelColor = Color.Gray
    )
    var isChecked by remember { mutableStateOf(true) }
    val state = viewModel.state.value

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorBlack)
    ) {
        state.loginResponse.let {
            Log.wtf("RESPONSE_DATA", state.loginResponse.toString())
            if (state.loginResponse?.status == true) {
//                navHostController.moveOnNewScreen(Screen.HomeScreen.route, true)
                state.loginResponse = null
                navHostController.navigate(Screen.HomeScreen.route) {
                    launchSingleTop =
                        true  // Ensures that if you are already on the HomeScreen, it won't add it again to the stack
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorBlack)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.home_backgroundrare),
                    contentDescription = null, // provide content description if needed
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Transparent), // make the image background transparent
                    contentScale = ContentScale.FillBounds // scale the image to fill the Box
                )
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Space(height = 50, width = 0)
                    Image(
                        painter = painterResource(id = R.drawable.attock_login_logo),
                        contentDescription = null, // provide content description if needed
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .background(Color.Transparent), // make the image background transparent
                        contentScale = ContentScale.FillBounds // scale the image to fill the Box
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(dashboardColor)
                            .height(350.dp)
                            .padding(start = 20.dp, end = 20.dp),
                        verticalArrangement = Arrangement.Top,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Space(height = 20, width = 0)
                        OutlinedTextField(
                            value = emailId,
                            onValueChange = { emailId = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp),
                            label = {
                                Text(
                                    text = stringResource(id = R.string.cell_number),
                                    fontFamily = fonts
                                )
                            },
                            singleLine = true,
                            placeholder = {
                                Text(
                                    text = stringResource(id = R.string.enter_your_username),
                                    fontFamily = fonts
                                )
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                            textStyle = androidx.compose.ui.text.TextStyle(fontFamily = fonts),
                            colors = outlinedTextFieldColors
                        )
                        Space(height = 16, width = 0)

                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp),
                            label = {
                                Text(
                                    text = stringResource(id = R.string.password),
                                    fontFamily = fonts
                                )
                            },
                            singleLine = true,
                            placeholder = {
                                Text(
                                    text = stringResource(id = R.string.enter_your_password),
                                    fontFamily = fonts
                                )
                            },
                            visualTransformation = if (passwordVisible) VisualTransformation.None else
                                PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                            textStyle = androidx.compose.ui.text.TextStyle(fontFamily = fonts),
                            trailingIcon = {
                                val image = if (passwordVisible) Icons.Filled.Visibility
                                else Icons.Filled.VisibilityOff
                                // Please provide localized description for accessibility services
                                val description =
                                    if (passwordVisible) "Hide password" else "Show password"
                                IconButton(onClick = {
                                    passwordVisible = !passwordVisible
                                }) {
                                    Icon(imageVector = image, description)
                                }
                            },
                            colors = outlinedTextFieldColors
                        )
                        Space(height = 10, width = 0)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { isChecked = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = Color.White,
                                    uncheckedColor = Color.Gray
                                ) // Set your button tint
                            )
                            Text(
                                text = stringResource(id = R.string.remember_me),
                                color = colorWhite,
                                style = customTextLabelSmallStyle,
                                modifier = Modifier
                                    .padding(
                                        start = 0.dp,
                                        top = 14.dp
                                    )
                            )
                            // Spacer to push the second text to the end
                            Spacer(modifier = Modifier.weight(1f))

                            Text(
                                text = stringResource(id = R.string.forgot_password),
                                color = colorWhite,
                                style = customTextLabelSmallStyle,
                                modifier = Modifier
                                    .padding(
                                        top = 15.dp,
                                        end = 0.dp
                                    )// Aligns the text to the end (right side)
                                    .clickable {
                                        navHostController.moveOnNewScreen(
                                            Screen.LoginScreen.route,
                                            true
                                        )
                                    }
                                    .weight(1f)

                            )
                        }
                        Space(height = 16, width = 0)
                        CustomButton(
                            name = stringResource(id = R.string.login),
                            onButtonClick = {
                                if (emailId.text.isNullOrEmpty() && password.text.isNullOrEmpty()) {
                                    Toast.makeText(
                                        context,
                                        "Please enter correct detail.",
                                        Toast.LENGTH_SHORT
                                    )
                                        .show()
                                } else {
                                    viewModel.getLogin(
                                        USER_AUTHENTICATE + emailId.text
                                                + "&Password=" + password.text + "&IMEI=865753025921006"
                                    )
                                }
                            },
                            paddingTop = 10,
                            paddingHorizontal = 10,
                            modifier = Modifier.height(60.dp)
                        )
                    }

                }
            }
        }


        if (state.loginResponse?.status == false) {
            Toast.makeText(
                context,
                state.loginResponse?.msg ?: "Incorrect Id or Password",
                Toast.LENGTH_SHORT
            )
                .show()

            state.loginResponse = null
            navHostController.navigate(Screen.HomeScreen.route) {
                launchSingleTop =
                    true  // Ensures that if you are already on the HomeScreen, it won't add it again to the stack
            }
        }
        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }


    }

}

