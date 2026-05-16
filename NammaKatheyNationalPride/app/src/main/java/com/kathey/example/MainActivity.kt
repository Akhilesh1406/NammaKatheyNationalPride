package com.kathey.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kathey.example.ui.theme.NammaKatheyNationalPrideTheme
import com.kathey.example.frontend.HomeScreen
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.kathey.example.frontend.ProfileScreen
import com.kathey.example.frontend.MainAppScreen
import com.kathey.example.frontend.LoginScreen
import com.kathey.example.frontend.MainAppScreen
import com.kathey.example.data.UserManager
import androidx.compose.ui.platform.LocalContext
import com.kathey.example.data.PreferenceManager



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

            setContent {
                setContent {

                    NammaKatheyNationalPrideTheme {

                        var isLoggedIn by remember {
                            mutableStateOf(false)
                        }

                        var isKannada by remember {
                            mutableStateOf(false)
                        }
                        var userName by remember { mutableStateOf("") }
                        var phoneNumber by remember { mutableStateOf("") }
                        val context = LocalContext.current

                        if (isLoggedIn) {

                            MainAppScreen(
                                isKannada = isKannada,
                                onLanguageChange = {
                                    isKannada = !isKannada
                                },
                                userName = userName,
                                phoneNumber = phoneNumber,


                            )
                        } else {
                            LoginScreen(
                                onLoginSuccess = { name, phone ->
                                    userName = name
                                    phoneNumber = phone
                                    UserManager.userName = name
                                    UserManager.phoneNumber = phone
                                    PreferenceManager.saveUser(
                                        context,
                                        name,
                                        phone
                                    )
                                    isLoggedIn = true
                                }
                            )


                        }
                    }
                }

                }
            }
            }




