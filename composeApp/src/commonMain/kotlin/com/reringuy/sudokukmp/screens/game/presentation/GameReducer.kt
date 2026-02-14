package com.reringuy.sudokukmp.screens.game.presentation

import com.reringuy.sudokukmp.utils.OperationHandler
import com.reringuy.sudokukmp.utils.Reducer

class GameReducer : Reducer<GameReducer.GameState, GameReducer.GameEvent, GameReducer.GameEffect> {
    sealed class GameEvent : Reducer.ViewEvent {
        data class OnSelectCell(val position: Pair<Int, Int>) : GameEvent()
        data class LoadExpectedBoard(val board: OperationHandler<Map<Pair<Int, Int>, Int>>) :
            GameEvent()

        data class LoadGameBoard(
            val board: Map<Pair<Int, Int>, Int?>,
            val removedNumbers: List<Int>,
        ) : GameEvent()

        data class AddNumber(val number: Int) : GameEvent()
        data object GameDone : GameEvent()
    }


    sealed class GameEffect : Reducer.ViewEffect {
        data object BoardCreated : GameEffect()
        data object GameDone : GameEffect()
    }

    data class GameState(
        val expectedBoard: OperationHandler<Map<Pair<Int, Int>, Int>>,
        val gameBoard: OperationHandler<Map<Pair<Int, Int>, Int?>>,
        val availableNumbers: List<Int>,
        val selectedCell: Pair<Int, Int>?,
        val highlightedNumber: Int?,
        val errors: List<Pair<Int, Int>>,
    ) : Reducer.ViewState {
        companion object {
            val initialState = GameState(
                expectedBoard = OperationHandler.Waiting,
                gameBoard = OperationHandler.Loading,
                availableNumbers = emptyList(),
                selectedCell = null,
                highlightedNumber = null,
                errors = emptyList()
            )
        }

    }

    override fun reduce(
        previousState: GameState,
        event: GameEvent,
    ): Pair<GameState, GameEffect?> {
        return when (event) {
            is GameEvent.AddNumber -> {
                val previousBoard =
                    (previousState.gameBoard as OperationHandler.Success).data.toMutableMap()

                if (previousBoard[previousState.selectedCell] != null && previousState.selectedCell !in previousState.errors)
                    return previousState to null

                val expectedBoard = (previousState.expectedBoard as OperationHandler.Success).data
                val errors = previousState.errors.toMutableList()
                val updatedAvailableNumbers = mutableSetOf<Int>()

                previousBoard[previousState.selectedCell!!] = event.number

                if (previousBoard[previousState.selectedCell] != expectedBoard[previousState.selectedCell] && previousState.selectedCell !in errors)
                    errors.add(previousState.selectedCell)

                if (previousBoard[previousState.selectedCell] == expectedBoard[previousState.selectedCell] && previousState.selectedCell in errors)
                    errors.remove(previousState.selectedCell)

                previousBoard.map { (key, value) ->
                    if (value == null) {
                        updatedAvailableNumbers.add(expectedBoard[key]!!)
                    }
                }

                Pair(
                    previousState.copy(
                        gameBoard = OperationHandler.Success(previousBoard),
                        errors = errors,
                        availableNumbers = updatedAvailableNumbers.toList().sorted(),
                        highlightedNumber = event.number
                    ),
                    if (updatedAvailableNumbers.isEmpty() && errors.isEmpty())
                        GameEffect.GameDone
                    else
                        null
                )
            }

            GameEvent.GameDone -> {
                previousState to null
            }

            is GameEvent.LoadExpectedBoard -> {
                if (event.board is OperationHandler.Success)
                    return previousState.copy(expectedBoard = event.board) to GameEffect.BoardCreated
                previousState.copy(expectedBoard = event.board) to null

            }

            is GameEvent.LoadGameBoard -> {
                Pair(
                    previousState.copy(
                        gameBoard = OperationHandler.Success(event.board),
                        availableNumbers = event.removedNumbers.sorted()
                    ),
                    null
                )
            }

            is GameEvent.OnSelectCell -> {
                val gameBoard = (previousState.gameBoard as OperationHandler.Success).data
                Pair(
                    previousState.copy(
                        selectedCell = event.position,
                        highlightedNumber = gameBoard[event.position]
                    ),
                    null
                )
            }
        }
    }
}