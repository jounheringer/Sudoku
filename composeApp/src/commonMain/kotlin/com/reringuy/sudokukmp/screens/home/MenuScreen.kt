package com.reringuy.sudokukmp.screens.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.reringuy.sudokukmp.componentns.SudokuLogo
import com.reringuy.sudokukmp.utils.Difficulty

//@Composable fun MenuScreenWrapper() {}

@Composable
fun MenuScreen(onNavigateToGame: (Difficulty) -> Unit) {
    var onSelectNewGame by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SudokuLogo()
            Text(text = "Sudoku", style = MaterialTheme.typography.headlineLarge)
        }

        AnimatedVisibility(
            visible = !onSelectNewGame,
            exit = scaleOut()
        ) {
            Button(onClick = { onSelectNewGame = true }, modifier = Modifier.fillMaxWidth()) {
                Text(text = "Novo Jogo", style = MaterialTheme.typography.titleLarge)
            }
        }

        AnimatedVisibility(visible = onSelectNewGame, enter = scaleIn()) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { onNavigateToGame(Difficulty.EASY) }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Fácil", style = MaterialTheme.typography.titleLarge)
                }
                Button(onClick = { onNavigateToGame(Difficulty.MEDIUM) }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Médio", style = MaterialTheme.typography.titleLarge)
                }
                Button(onClick = { onNavigateToGame(Difficulty.HARD) }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Difícil", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
    MenuScreen() {}
}


