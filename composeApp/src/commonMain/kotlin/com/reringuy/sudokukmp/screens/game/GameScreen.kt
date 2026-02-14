package com.reringuy.sudokukmp.screens.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.Button
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.reringuy.sudokukmp.componentns.Loading
import com.reringuy.sudokukmp.screens.game.presentation.GameReducer
import com.reringuy.sudokukmp.screens.game.presentation.GameViewModel
import com.reringuy.sudokukmp.utils.Difficulty
import com.reringuy.sudokukmp.utils.OperationHandler
import com.reringuy.sudokukmp.utils.rememberFlowWithLifecycle

@Composable
fun GameScreenWrapper(difficulty: Difficulty, onGameDone: () -> Unit) {
    val gameViewModel: GameViewModel = viewModel()

    val state by gameViewModel.state.collectAsState()
    val effects = rememberFlowWithLifecycle(gameViewModel.effect)

    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                GameReducer.GameEffect.BoardCreated -> {
                    gameViewModel.loadBoard(difficulty)
                }

                GameReducer.GameEffect.GameDone -> {
                    onGameDone()
                }
            }
        }
    }


    if (state.gameBoard is OperationHandler.Success) {
        GameScreen(
            boardMap = (state.gameBoard as OperationHandler.Success).data,
            state = state,
            onSelectCell = gameViewModel::onSelectCell,
            onAddNumber = gameViewModel::onAddNumber
        )
    } else {
        Loading()
    }
}

@Composable
fun GameScreen(
    boardMap: Map<Pair<Int, Int>, Int?>,
    state: GameReducer.GameState,
    onSelectCell: (Pair<Int, Int>) -> Unit,
    onAddNumber: (Int) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            repeat(9) { row ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    repeat(9) { col ->
                        Box(
                            modifier = Modifier
                                .clickable {
                                    onSelectCell(row to col)
                                }
                                .weight(1f)
                                .aspectRatio(1f)
                                .background(
                                    if (state.selectedCell == row to col)
                                        MaterialTheme.colorScheme.primaryContainer
                                    else if (boardMap[row to col] == state.highlightedNumber && state.highlightedNumber != null)
                                        MaterialTheme.colorScheme.surfaceDim
                                    else
                                        Color.Transparent
                                )
                                .border(1.dp, Color.Black)
                                .drawBehind {
                                    if (col.plus(1) % 3 == 0 && col < 8) {
                                        drawLine(
                                            strokeWidth = 10f,
                                            brush = Brush.verticalGradient(
                                                colors = listOf(
                                                    Color.Black,
                                                    Color.Black
                                                )
                                            ),
                                            start = Offset(size.width, 0f),
                                            end = Offset(size.width, size.height),
                                        )
                                    }

                                    if (row.plus(1) % 3 == 0 && row < 8) {
                                        drawLine(
                                            strokeWidth = 10f,
                                            brush = Brush.verticalGradient(
                                                colors = listOf(
                                                    Color.Black,
                                                    Color.Black
                                                )
                                            ),
                                            start = Offset(0f, size.width),
                                            end = Offset(size.height, size.width),
                                        )
                                    }


                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = boardMap[row to col]?.toString() ?: "",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (row to col in state.errors) Color.Red else Color.Black,
                                fontWeight = if (boardMap[row to col] == state.highlightedNumber) FontWeight.ExtraBold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }

        FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            state.availableNumbers.forEach {
                Button(
                    modifier = Modifier.padding(5.dp, 0.dp),
                    onClick = { onAddNumber(it) }
                ) {
                    Text(text = it.toString())
                }
            }
        }
    }
}
