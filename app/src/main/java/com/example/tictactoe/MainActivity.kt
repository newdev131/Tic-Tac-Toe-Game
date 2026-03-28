package com.example.tictactoe

import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvTurn: TextView
    private lateinit var tvStatus: TextView
    private lateinit var gameBoard: GridLayout
    private lateinit var btnReset: Button

    private val boardButtons = Array(3) { arrayOfNulls<Button>(3) }
    private val gameLogic = GameBoard()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        tvTurn = findViewById(R.id.tvTurn)
        tvStatus = findViewById(R.id.tvStatus)
        gameBoard = findViewById(R.id.gameBoard)
        btnReset = findViewById(R.id.btnReset)

        // Create game board buttons programmatically
        createBoardButtons()

        // Set click listener for reset button
        btnReset.setOnClickListener {
            resetGame()
        }

        // Update turn display
        updateTurnDisplay()
    }

    private fun createBoardButtons() {
        val buttonSize = 100 // dp
        val pixels = (buttonSize * resources.displayMetrics.density).toInt()

        for (i in 0..2) {
            for (j in 0..2) {
                val button = Button(this)
                button.layoutParams = GridLayout.LayoutParams().apply {
                    width = pixels
                    height = pixels
                    setMargins(4, 4, 4, 4)
                }

                button.setBackgroundColor(ContextCompat.getColor(this, R.color.white))
                button.setTextColor(ContextCompat.getColor(this, R.color.black))
                button.textSize = 32f
                button.isAllCaps = false

                // Set tag to identify position
                button.tag = Pair(i, j)

                button.setOnClickListener { view ->
                    val btn = view as Button
                    val (row, col) = btn.tag as Pair<Int, Int>
                    onBoardButtonClick(row, col, btn)
                }

                gameBoard.addView(button)
                boardButtons[i][j] = button
            }
        }
    }

    private fun onBoardButtonClick(row: Int, col: Int, button: Button) {
        // Try to make a move
        if (gameLogic.makeMove(row, col)) {
            // Update button text
            button.text = gameLogic.getCurrentPlayer()

            // Style based on player
            if (gameLogic.getCurrentPlayer() == "X") {
                button.setTextColor(ContextCompat.getColor(this, R.color.player_x))
            } else {
                button.setTextColor(ContextCompat.getColor(this, R.color.player_o))
            }

            // Check for winner
            val winner = gameLogic.checkWinner()

            when {
                winner.isNotEmpty() && winner != "Draw" -> {
                    // Someone won
                    tvStatus.text = "Player $winner Wins! 🎉"
                    tvTurn.text = ""
                    disableAllButtons()
                    showToast("Player $winner wins!")
                }
                winner == "Draw" -> {
                    // Game is draw
                    tvStatus.text = "It's a Draw! 🤝"
                    tvTurn.text = ""
                    showToast("Game ended in a draw!")
                }
                else -> {
                    // Game continues, switch player
                    gameLogic.switchPlayer()
                    updateTurnDisplay()
                }
            }
        }
    }

    private fun updateTurnDisplay() {
        if (gameLogic.isGameActive()) {
            tvTurn.text = "Player ${gameLogic.getCurrentPlayer()}'s Turn"
            tvStatus.text = ""
        }
    }

    private fun resetGame() {
        // Reset game logic
        gameLogic.resetGame()

        // Clear all buttons
        for (i in 0..2) {
            for (j in 0..2) {
                boardButtons[i][j]?.text = ""
                boardButtons[i][j]?.isEnabled = true
            }
        }

        // Update display
        updateTurnDisplay()
        showToast("New Game Started!")
    }

    private fun disableAllButtons() {
        for (i in 0..2) {
            for (j in 0..2) {
                boardButtons[i][j]?.isEnabled = false
            }
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    // Handle configuration changes (screen rotation)
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        // Save game state
        outState.putSerializable("board_state", gameLogic.getBoardState())
        outState.putString("current_player", gameLogic.getCurrentPlayer())
        outState.putBoolean("game_active", gameLogic.isGameActive())
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

        // Restore game state would require additional implementation
        // This is a more advanced feature you can add later
    }
}