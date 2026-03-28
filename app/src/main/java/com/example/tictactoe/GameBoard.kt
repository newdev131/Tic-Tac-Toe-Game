package com.example.tictactoe

class GameBoard {
    private val board = arrayOf(
        arrayOf("", "", ""),
        arrayOf("", "", ""),
        arrayOf("", "", "")
    )

    private var currentPlayer = "X"
    private var gameActive = true
    private var moveCount = 0

    // Get current player
    fun getCurrentPlayer(): String = currentPlayer

    // Make a move
    fun makeMove(row: Int, col: Int): Boolean {
        return if (gameActive && board[row][col].isEmpty()) {
            board[row][col] = currentPlayer
            moveCount++
            true
        } else {
            false
        }
    }

    // Check for winner
    fun checkWinner(): String {
        // Check rows
        for (i in 0..2) {
            if (board[i][0].isNotEmpty() &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                gameActive = false
                return board[i][0]
            }
        }

        // Check columns
        for (j in 0..2) {
            if (board[0][j].isNotEmpty() &&
                board[0][j] == board[1][j] &&
                board[1][j] == board[2][j]) {
                gameActive = false
                return board[0][j]
            }
        }

        // Check diagonals
        if (board[0][0].isNotEmpty() &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
            gameActive = false
            return board[0][0]
        }

        if (board[0][2].isNotEmpty() &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {
            gameActive = false
            return board[0][2]
        }

        // Check for draw
        if (moveCount == 9) {
            gameActive = false
            return "Draw"
        }

        return ""
    }

    // Switch player
    fun switchPlayer() {
        currentPlayer = if (currentPlayer == "X") "O" else "X"
    }

    // Reset game
    fun resetGame() {
        for (i in 0..2) {
            for (j in 0..2) {
                board[i][j] = ""
            }
        }
        currentPlayer = "X"
        gameActive = true
        moveCount = 0
    }

    // Check if game is active
    fun isGameActive(): Boolean = gameActive

    // Get board state (useful for saving state)
    fun getBoardState(): Array<Array<String>> = board.copyOf()
}