package com.example.unscramble.ui

data class GameUiState(
    val currentScrambledWord: String = "",
    val isGuessedWordWrong: Boolean = false, // Biến báo lỗi khi đoán sai
    val score: Int = 0,                      // Điểm số hiện tại
    val currentWordCount: Int = 1,           // Số thứ tự từ đang chơi
    val isGameOver: Boolean = false          // Trạng thái kết thúc game
)