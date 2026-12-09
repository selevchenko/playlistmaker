package com.example.sprint7training.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.sprint7training.ui.pager.PagerScreen
import com.example.sprint7training.ui.practice.PracticeScreen
import com.example.sprint7training.ui.tabs.TabsScreen

@Composable
fun Sprint7NavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = Sprint7Route.PRACTICE.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Sprint7Route.PRACTICE.route) {
            PracticeScreen()
        }
        composable(route = Sprint7Route.PAGER.route) {
            PagerScreen()
        }
        composable(route = Sprint7Route.TABS.route) {
            TabsScreen()
        }
    }
}
