package com.reringuy.sudokukmp.screens.game.presentation

import androidx.lifecycle.viewModelScope
import com.reringuy.sudokukmp.utils.BaseViewModel
import com.reringuy.sudokukmp.utils.Difficulty
import com.reringuy.sudokukmp.utils.OperationHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch

class GameViewModel :
    BaseViewModel<GameReducer.GameState, GameReducer.GameEvent, GameReducer.GameEffect>(
        initialState = GameReducer.GameState.initialState,
        reducer = GameReducer()
    ) {
    init {
        loadExpectedBoard()
    }

    private fun loadExpectedBoard() {
        viewModelScope.launch(Dispatchers.IO) {
            sendEvent(GameReducer.GameEvent.LoadExpectedBoard(OperationHandler.Loading))
            var board = initializeBoard()
            var boardDone = false
            var initialRow: Int
            var lastRowItem: Int

            var initialCol: Int
            var lastColItem: Int

            boardLoop@ while (!boardDone) {
                board = initializeBoard()
                repeat(9) { blockCount ->
                    val currentBlock = mutableMapOf<Pair<Int, Int>, Int>()
                    val currentRow = mutableListOf<Int>()
                    val currentCollumn = mutableListOf<Int>()

                    initialRow = (blockCount / 3) * 3
                    lastRowItem = initialRow + 2

                    initialCol = (blockCount % 3) * 3
                    lastColItem = initialCol + 2


                    for (row in initialRow..lastRowItem) {
                        for (col in initialCol..lastColItem) {
                            currentBlock[row to col] = 0
                        }
                    }

                    for (row in initialRow..lastRowItem) {
                        if (blockCount > 0) {
                            currentRow.clear()
                            currentRow.addAll(
                                board.map {
                                    if (it.key.first == row)
                                        it.value
                                    else 0
                                }.filter { it != 0 }
                            )
                        }
                        for (col in initialCol..lastColItem) {
                            if (currentBlock[row to col] == 0) {
                                val randNumber: Int
                                if (blockCount == 0) {
                                    randNumber = (1..9)
                                        .filter { it !in currentBlock.values }
                                        .random()
                                    currentBlock[row to col] = randNumber
                                } else {
                                    currentCollumn.clear()
                                    currentCollumn.addAll(
                                        board.map {
                                            if (it.key.second == col)
                                                it.value
                                            else
                                                0
                                        }.filter { it != 0 }
                                    )

                                    val availableNumbers = (1..9)
                                        .filter { it !in currentCollumn && it !in currentRow && it !in currentBlock.values }

                                    if (availableNumbers.isEmpty())
                                        continue@boardLoop

                                    randNumber = availableNumbers.random()

                                    currentBlock[row to col] = randNumber
                                }
                            }
                        }
                    }

                    currentBlock.forEach {
                        board[it.key] = it.value
                    }

                }

                boardDone = board.none { it.value == 0 }
            }

            sendEventForEffect(
                GameReducer.GameEvent.LoadExpectedBoard(
                    OperationHandler.Success(
                        board
                    )
                )
            )
        }
    }

    fun loadBoard(difficulty: Difficulty) {
        viewModelScope.launch(Dispatchers.IO) {
            val expectedBoard = (state.value.expectedBoard as OperationHandler.Success).data
            val blocksToRemove = when (difficulty) {
                Difficulty.EASY -> 30
                Difficulty.MEDIUM -> 40
                Difficulty.HARD -> 50
            }
            val removedCoordinates = mutableListOf<Pair<Int, Int>>()
            val removedNumbers = mutableSetOf<Int>()
            val auxBoard = mutableMapOf<Pair<Int, Int>, Int?>()

            var validCordinate = false
            var randomXY: Pair<Int, Int> = 0 to 0

            auxBoard.putAll(expectedBoard)

            repeat(blocksToRemove) {
                validCordinate = false
                while (!validCordinate) {
                    randomXY = (0..8).random() to (0..8).random()
                    if (!removedCoordinates.contains(randomXY))
                        validCordinate = true
                }

                removedCoordinates.add(randomXY)
                removedNumbers.add(auxBoard[randomXY]!!)
                auxBoard[randomXY] = null
            }

            sendEvent(GameReducer.GameEvent.LoadGameBoard(auxBoard, removedNumbers.toList()))
        }
    }

    fun onSelectCell(key: Pair<Int, Int>) {
        viewModelScope.launch {
            sendEvent(GameReducer.GameEvent.OnSelectCell(key))
        }
    }

    fun onAddNumber(number: Int) {
        viewModelScope.launch {
            if (state.value.selectedCell != null) {
                sendEventForEffect(GameReducer.GameEvent.AddNumber(number))
            }
        }
    }

    private fun initializeBoard(): MutableMap<Pair<Int, Int>, Int> {
        val board = mutableMapOf<Pair<Int, Int>, Int>()

        repeat(9) { col ->
            repeat(9) { row ->
                board[row to col] = 0
            }
        }

        return board
    }
}