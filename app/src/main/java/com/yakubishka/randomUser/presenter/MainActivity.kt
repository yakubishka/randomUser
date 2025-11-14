package com.yakubishka.randomUser.presenter

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.yakubishka.randomUser.presenter.feature.detail.detailScreen
import com.yakubishka.randomUser.presenter.feature.list.listScreen
import com.yakubishka.randomUser.presenter.theme.RandomUserAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
internal class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RandomUserAppTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = Routes.list,
                ) {
                    listScreen(navController = navController)
                    detailScreen(navController = navController)
                }
            }
        }
    }
}