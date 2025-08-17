
package com.mycompany.pong;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 *
 * @author abderrahim
 */


public class GamePanel extends JPanel implements ActionListener  {
    private Ball ball;
    private GameManager gameManager;
    private GameState gameState;
    private Timer gameTimer;
    private boolean[] keysPressed;

    public GamePanel() {
       initializeComponents();
        setupPanel();
        showMenu();
      
        
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
     
    }

    private void initializeComponents() {
       ball = new Ball(300, 200, 5, 3, 2, Color.RED, 20);
        
    }

    private void setupPanel() {
        this.setPreferredSize(new Dimension(GameConfig.SCREEN_WIDTH, GameConfig.SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.setVisible(true);
    }

    private void showMenu() {
        gameState = GameState.MENU;
        repaint();
    }
        public void startGame() {
        gameManager.reset();
        gameState = GameState.PLAYING;
        
        gameTimer = new Timer(gameManager.getCurrentDelay(), this);
        gameTimer.start();
    }
        
         public void pauseGame() {
        if (gameState == GameState.PLAYING) {
            gameState = GameState.PAUSED;
            gameTimer.stop();
        } else if (gameState == GameState.PAUSED) {
            gameState = GameState.PLAYING;
            gameTimer.start();
        }
    }
    
    
}
