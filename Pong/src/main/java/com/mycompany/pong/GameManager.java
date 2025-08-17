/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pong;

/**
 *
 * @author abderrahim
 */
public class GameManager {
    private int player_score;
    private int pc_score;
    private int highScore;
    private int level;
    private int currentDelay;
    
    public GameManager () {
        reset();
    }

    void reset() {
        player_score = 0;
        pc_score = 0;
        level = 1;
        currentDelay = GameConfig.INITIAL_DELAY;
    }
    
    public void incrementPlayerScore() {
    player_score++;

    // Increase level every 5 apples
    if (player_score % 5 == 0) {
        level++;
        increaseSpeed();
        }

    if (player_score > highScore) {
        highScore = player_score;
        }
    }
    
    public void incrementPcScore() {
    pc_score++;

    // Increase level every 5 apples
    if (pc_score % 5 == 0) {
        level++;
        decreaseSpeed();
        }

    if (player_score > highScore) {
        highScore = player_score;
        }
    }   
    
    private void increaseSpeed() {
    if (currentDelay > GameConfig.MIN_DELAY) {
        currentDelay = Math.max(GameConfig.MIN_DELAY, 
                              currentDelay - GameConfig.DELAY_DECREASE);
        }
    }

    private void decreaseSpeed() {
        if (currentDelay < GameConfig.INITIAL_DELAY) {
            currentDelay = Math.min(GameConfig.MIN_DELAY, 
                              currentDelay + GameConfig.INITIAL_DELAY);
        }
    }

    public int getPlayer_score() {
        return player_score;
    }

    public void setPlayer_score(int player_score) {
        this.player_score = player_score;
    }

    public int getPc_score() {
        return pc_score;
    }

    public void setPc_score(int pc_score) {
        this.pc_score = pc_score;
    }

    public int getHighScore() {
        return highScore;
    }

    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getCurrentDelay() {
        return currentDelay;
    }

    public void setCurrentDelay(int currentDelay) {
        this.currentDelay = currentDelay;
    }

    

}
