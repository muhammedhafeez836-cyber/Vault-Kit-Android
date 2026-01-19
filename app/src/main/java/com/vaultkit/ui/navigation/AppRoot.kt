package com.vaultkit.ui.navigation

import android.net.Uri
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vaultkit.security.AppLockManager
import com.vaultkit.ui.screens.AddEditItemScreen
import com.vaultkit.ui.screens.EmergencyModeScreen
import com.vaultkit.ui.screens.HomeScreen
import com.vaultkit.ui.screens.ItemDetailScreen
import com.vaultkit.ui.screens.ItemListScreen
import com.vaultkit.ui.screens.LockScreen
import com.vaultkit.ui.screens.OnboardingScreen
import com.vaultkit.ui.screens.SettingsScreen
import com.vaultkit.viewmodel.SessionViewModel

@Composable
fun AppRoot(
    modifier: Modifier,
    lockManager: AppLockManager
) {
    val sessionViewModel: SessionViewModel = hiltViewModel()
    val isUnlocked by sessionViewModel.isUnlocked.collectAsState()
    val onboardingComplete by sessionViewModel.onboardingComplete.collectAsState()

    Box(
        modifier = modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        lockManager.touch()
                        tryAwaitRelease()
                    }
                )
            }
    ) {
        when {
            !onboardingComplete -> OnboardingScreen()
            !isUnlocked -> LockScreen()
            else -> AppNav(lockManager = lockManager)
        }
    }
}

@Composable
private fun AppNav(
    lockManager: AppLockManager
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                onEmergency = { navController.navigate(Routes.EMERGENCY) },
                onList = { query ->
                    val encoded = Uri.encode(query)
                    navController.navigate("${Routes.LIST}?query=$encoded")
                },
                onSettings = { navController.navigate(Routes.SETTINGS) },
                onAdd = { navController.navigate("${Routes.EDIT}/new") },
                onView = { navController.navigate("${Routes.DETAIL}/$it") }
            )
        }
        composable(Routes.EMERGENCY) {
            EmergencyModeScreen(
                onBack = { navController.popBackStack() },
                onQuickLock = { lockManager.lock() },
                onView = { navController.navigate("${Routes.DETAIL}/$it") }
            )
        }
        composable(
            route = "${Routes.LIST}?query={query}",
            arguments = listOf(navArgument("query") { type = NavType.StringType; defaultValue = "" })
        ) {
            ItemListScreen(
                onBack = { navController.popBackStack() },
                onAdd = { navController.navigate("${Routes.EDIT}/new") },
                onView = { navController.navigate("${Routes.DETAIL}/$it") },
                initialQuery = it.arguments?.getString("query") ?: ""
            )
        }
        composable(
            route = "${Routes.DETAIL}/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) {
            ItemDetailScreen(
                onBack = { navController.popBackStack() },
                onEdit = { navController.navigate("${Routes.EDIT}/$it") }
            )
        }
        composable(
            route = "${Routes.EDIT}/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) {
            AddEditItemScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
