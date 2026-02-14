package com.reringuy.sudokukmp.screens.gameover

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GameOverScreen(onRestart: () -> Unit, onNavigateToMenu: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Game Over",
                style = MaterialTheme.typography.displayLarge
            )

            Button(onClick = onRestart) {
                Text(text = "Reiniciar Jogo", style = MaterialTheme.typography.titleMedium)
            }

            OutlinedButton(onClick = onNavigateToMenu) {
                Text(text = "Voltar ao Inicio", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}