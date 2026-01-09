package com.example.myapplication.ui

data class GameUiState(
    val word: String = "",
    val wordCount: Int = 1,
    val isGuessWordWrong: Boolean = false,
    val isGameOver: Boolean = false
)
