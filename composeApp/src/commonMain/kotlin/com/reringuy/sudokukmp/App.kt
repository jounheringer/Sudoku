package com.reringuy.sudokukmp

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import co.touchlab.kermit.Logger
import com.reringuy.sudokukmp.screens.game.GameScreenWrapper
import com.reringuy.sudokukmp.screens.game.presentation.GameViewModel
import com.reringuy.sudokukmp.screens.gameover.GameOverScreen
import com.reringuy.sudokukmp.screens.home.MenuScreen
import com.reringuy.sudokukmp.utils.Game
import com.reringuy.sudokukmp.utils.GameOver
import com.reringuy.sudokukmp.utils.Menu
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch

@OptIn(ExperimentalComposeUiApi::class)
@Composable
@Preview
fun App() {
    val navController = rememberNavController()

    MaterialTheme {
        NavHost(
            navController = navController,
            startDestination = Menu,
            enterTransition = { slideInHorizontally() },
            exitTransition = { slideOutVertically() }
        ) {
            composable<Menu> {
                LaunchedEffect(Unit) {
                    navController.currentBackStack.collect { backStackEntries ->
                        Logger.d("NavState.Menu") { backStackEntries.toString() }
                    }
                }
                MenuScreen {
                    navController.navigate(Game(it)) {
                        launchSingleTop = true
                    }
                }
            }

            composable<Game> {
                LaunchedEffect(Unit) {
                    navController.currentBackStack.collect { backStackEntries ->
                        Logger.d("NavState.Game") { backStackEntries.toString() }
                    }
                }
                val args = it.toRoute<Game>()
                GameScreenWrapper(difficulty = args.mode) {
                    navController.navigate(GameOver(args.mode)) {
                        popUpTo(Game::class) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }

            composable<GameOver> {
                LaunchedEffect(Unit) {
                    navController.currentBackStack.collect { backStackEntries ->
                        Logger.d("NavState.GameOver") { backStackEntries.toString() }
                    }
                }
                val args = it.toRoute<GameOver>()
                GameOverScreen(
                    onRestart = {
                        navController.navigate(Game(args.mode)) {
                            popUpTo(GameOver::class) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onNavigateToMenu = {
                        navController.popBackStack(route = Menu, inclusive = false)
                    }
                )
            }
        }
    }
}