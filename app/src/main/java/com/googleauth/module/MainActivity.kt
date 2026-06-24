package com.googleauth.module

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.googleauth.module.di.AppContainer
import com.googleauth.module.navigation.AppNavGraph
import com.googleauth.module.ui.theme.GoogleAuthModuleTheme

class MainActivity : ComponentActivity() {

    private lateinit var appContainer: AppContainer

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        appContainer =
            AppContainer(applicationContext)

        setContent {

            GoogleAuthModuleTheme {

                AppNavGraph(
                    authViewModel = appContainer.authViewModel
                )

            }

        }

    }

}