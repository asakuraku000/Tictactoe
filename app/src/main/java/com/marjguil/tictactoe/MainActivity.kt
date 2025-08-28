package com.marjguil.tictactoe

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.graphics.Color
import android.graphics.drawable.ColorDrawable

class MainActivity : AppCompatActivity() {
    
    private lateinit var gameButtons: Array<Button>
    private lateinit var restartButton: Button
    private lateinit var player1Name: EditText
    private lateinit var player2Name: EditText
    
    private var player1Turn = true
    private var currentPlayer1Name = "Player 1"
    private var currentPlayer2Name = "Player 2"
    private var lastWinner = ""
    private var gameActive = true
    private var roundCount = 0
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Set title bar color to #590de3
        supportActionBar?.let { actionBar ->
            actionBar.setBackgroundDrawable(ColorDrawable(Color.parseColor("#590de3")))
            actionBar.title = "Tic Tac Toe"
        }
        
        initializeViews()
        setupGameButtons()
        setupRestartButton()
    }
    
    private fun initializeViews() {
        // Initialize game buttons
        gameButtons = arrayOf(
            findViewById(R.id.button1),
            findViewById(R.id.button2),
            findViewById(R.id.button3),
            findViewById(R.id.button4),
            findViewById(R.id.button5),
            findViewById(R.id.button6),
            findViewById(R.id.button7),
            findViewById(R.id.button8),
            findViewById(R.id.button9)
        )
        
        // Initialize other views
        restartButton = findViewById(R.id.restartButton)
        player1Name = findViewById(R.id.player1Name)
        player2Name = findViewById(R.id.player2Name)
    }
    
    private fun setupGameButtons() {
        gameButtons.forEachIndexed { index, button ->
            button.setOnClickListener { onGameButtonClick(index) }
        }
    }
    
    private fun setupRestartButton() {
        restartButton.setOnClickListener { restartGame() }
    }
    
    private fun onGameButtonClick(index: Int) {
        if (!gameActive || gameButtons[index].text.toString().isNotEmpty()) {
            return
        }
        
        // Check if names are entered before starting the game
        if (roundCount == 0 && !validatePlayerNames()) {
            return
        }
        
        // Update player names if this is the first move
        if (roundCount == 0) {
            updatePlayerNames()
        }
        
        // Make the move
        if (player1Turn) {
            gameButtons[index].text = "X"
            gameButtons[index].setTextColor(Color.TRANSPARENT) // Make text transparent
            gameButtons[index].setBackgroundResource(R.drawable.cross)
        } else {
            gameButtons[index].text = "O"
            gameButtons[index].setTextColor(Color.TRANSPARENT) // Make text transparent
            gameButtons[index].setBackgroundResource(R.drawable.circle)
        }
        
        roundCount++
        
        // Check for win or draw
        if (checkForWin()) {
            val winner = if (player1Turn) currentPlayer1Name else currentPlayer2Name
            gameActive = false
            showToast("$winner wins!")
            lastWinner = winner
            return
        }
        
        if (roundCount == 9) {
            gameActive = false
            showToast("It's a draw!")
            return
        }
        
        // Switch players
        player1Turn = !player1Turn
    }
    
    private fun validatePlayerNames(): Boolean {
        val name1 = player1Name.text.toString().trim()
        val name2 = player2Name.text.toString().trim()
        
        if (name1.isEmpty() || name2.isEmpty()) {
            showToast("Please enter both player names before starting!")
            return false
        }
        
        return true
    }
    
    private fun updatePlayerNames() {
        currentPlayer1Name = player1Name.text.toString().trim()
        currentPlayer2Name = player2Name.text.toString().trim()
    }
    
    private fun checkForWin(): Boolean {
        val field = Array(3) { Array(3) { "" } }
        
        // Fill the field array
        for (i in 0..2) {
            for (j in 0..2) {
                field[i][j] = gameButtons[i * 3 + j].text.toString()
            }
        }
        
        // Check rows
        for (i in 0..2) {
            if (field[i][0] == field[i][1] && 
                field[i][0] == field[i][2] && 
                field[i][0].isNotEmpty()) {
                return true
            }
        }
        
        // Check columns
        for (i in 0..2) {
            if (field[0][i] == field[1][i] && 
                field[0][i] == field[2][i] && 
                field[0][i].isNotEmpty()) {
                return true
            }
        }
        
        // Check diagonals
        if (field[0][0] == field[1][1] && 
            field[0][0] == field[2][2] && 
            field[0][0].isNotEmpty()) {
            return true
        }
        
        if (field[0][2] == field[1][1] && 
            field[0][2] == field[2][0] && 
            field[0][2].isNotEmpty()) {
            return true
        }
        
        return false
    }
    
    private fun restartGame() {
        // Clear the game board and reset buttons to default state
        gameButtons.forEach { button ->
            button.text = ""
            button.setTextColor(Color.BLACK) // Reset text color to default
            button.setBackgroundResource(android.R.drawable.btn_default) // Reset to default button background
        }
        
        // Reset game state
        roundCount = 0
        gameActive = true
        
        // Determine who goes first
        player1Turn = when (lastWinner) {
            currentPlayer1Name -> true
            currentPlayer2Name -> false
            else -> true // If it's the very first game or last game was a draw, player 1 starts
        }
        
        // Update player names if they've been changed
        if (player1Name.text.toString().trim().isNotEmpty() && 
            player2Name.text.toString().trim().isNotEmpty()) {
            updatePlayerNames()
        }
    }
    
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}