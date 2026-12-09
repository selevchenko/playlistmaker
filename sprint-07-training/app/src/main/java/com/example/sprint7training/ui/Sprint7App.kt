package com.example.sprint7training.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.sprint7training.ui.navigation.Sprint7NavHost
import com.example.sprint7training.ui.navigation.Sprint7Route

@Composable
fun Sprint7App(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val selectedIndex = Sprint7Route.entries
        .indexOfFirst { it.route == currentRoute }
        .coerceAtLeast(0)

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            TabRow(selectedTabIndex = selectedIndex) {
                Sprint7Route.entries.forEachIndexed { index, destination ->
                    Tab(
                        selected = selectedIndex == index,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(Sprint7Route.PRACTICE.route) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        text = {
                            Text(
                                text = stringResource(destination.labelRes),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    )
                }
            }
            Sprint7NavHost(
                navController = navController,
                startDestination = Sprint7Route.PRACTICE.route,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
