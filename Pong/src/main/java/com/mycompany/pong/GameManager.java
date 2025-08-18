package com.mycompany.pong;

public class GameManager {
    private int playerScore;
    private int pcScore;
    private int highScore;
    
    public GameManager() {
        reset();
    }
    
    public void reset() {
        playerScore = 0;
        pcScore = 0;
    }
    
    public void incrementPlayerScore() {
        playerScore++;
        if (playerScore > highScore) {
            highScore = playerScore;
        }
    }
    
    public void incrementPcScore() {
        pcScore++;
    }
    
    public boolean isGameWon() {
        return playerScore >= GameConfig.WINNING_SCORE || pcScore >= GameConfig.WINNING_SCORE;
    }
    
    public String getWinner() {
        if (playerScore >= GameConfig.WINNING_SCORE) return "Player Wins!";
        if (pcScore >= GameConfig.WINNING_SCORE) return "Computer Wins!";
        return "";
    }
    
    // Getters and setters
    public int getPlayerScore() { return playerScore; }
    public int getPcScore() { return pcScore; }
    public int getHighScore() { return highScore; }
}

