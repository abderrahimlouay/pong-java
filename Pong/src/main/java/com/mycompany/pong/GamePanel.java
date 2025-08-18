package com.mycompany.pong;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Ball ball;
    private Paddle playerPaddle;
    private Paddle computerPaddle;
    private GameManager gameManager;
    private GameState gameState;
    private Timer gameTimer;
    
    public GamePanel() {
        initializeComponents();
        setupPanel();
        showMenu();
    }
    
    private void initializeComponents() {
        gameManager = new GameManager();
        ball = new Ball(GameConfig.SCREEN_WIDTH/2, GameConfig.SCREEN_HEIGHT/2, 
                       GameConfig.BALL_SPEED, GameConfig.BALL_SPEED, 2, 
                       Color.WHITE, GameConfig.BALL_SIZE);
        
        playerPaddle = new Paddle(30, GameConfig.SCREEN_HEIGHT/2 - GameConfig.PADDLE_HEIGHT/2, 
                                 GameConfig.PADDLE_HEIGHT, GameConfig.PADDLE_SPEED, Color.BLUE);
        
        computerPaddle = new Paddle(GameConfig.SCREEN_WIDTH - 45, 
                                   GameConfig.SCREEN_HEIGHT/2 - GameConfig.PADDLE_HEIGHT/2,
                                   GameConfig.PADDLE_HEIGHT, GameConfig.PADDLE_SPEED, Color.RED);
    }
    
    private void setupPanel() {
        this.setPreferredSize(new Dimension(GameConfig.SCREEN_WIDTH, GameConfig.SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);
        this.setVisible(true);
        this.requestFocusInWindow();
    }
    
    private void showMenu() {
        gameState = GameState.MENU;
        repaint();
    }
    
    public void startGame() {
        gameManager.reset();
        ball.reset(GameConfig.SCREEN_WIDTH/2, GameConfig.SCREEN_HEIGHT/2);
        gameState = GameState.PLAYING;
        
        gameTimer = new Timer(16, this); // ~60 FPS
        gameTimer.start();
        this.requestFocusInWindow(); // Ensure focus when game starts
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
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameState == GameState.PLAYING) {
            updateGame();
        }
        repaint();
    }
    
    private void updateGame() {
        // Move ball
        ball.moveBall();
        
        // Check top/bottom collisions
        if (ball.getY() <= 0 || ball.getY() + ball.getDiameter() >= GameConfig.SCREEN_HEIGHT) {
            ball.reverseY();
        }
        
        // Check paddle collisions
        if (playerPaddle.checkCollision(ball) || computerPaddle.checkCollision(ball)) {
            ball.reverseX();
        }
        
        // Check scoring
        if (ball.getX() <= 0) {
            gameManager.incrementPcScore();
            ball.reset(GameConfig.SCREEN_WIDTH/2, GameConfig.SCREEN_HEIGHT/2);
        } else if (ball.getX() >= GameConfig.SCREEN_WIDTH) {
            gameManager.incrementPlayerScore();
            ball.reset(GameConfig.SCREEN_WIDTH/2, GameConfig.SCREEN_HEIGHT/2);
        }
        
        // Simple AI for computer paddle
        computerPaddle.paddleMove(ball.getY() + ball.getDiameter()/2);
        
        // Check win condition
        if (gameManager.isGameWon()) {
            gameState = GameState.GAME_OVER;
            gameTimer.stop();
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        switch (gameState) {
            case MENU:
                drawMenu(g);
                break;
            case PLAYING:
                drawGame(g);
                break;
            case PAUSED:
                drawGame(g);
                drawPaused(g);
                break;
            case GAME_OVER:
                drawGame(g);
                drawGameOver(g);
                break;
        }
    }
    
    private void drawMenu(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        FontMetrics fm = g.getFontMetrics();
        String title = "PONG";
        g.drawString(title, (GameConfig.SCREEN_WIDTH - fm.stringWidth(title))/2, 200);
        
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        fm = g.getFontMetrics();
        String instruction = "Press SPACE to start";
        g.drawString(instruction, (GameConfig.SCREEN_WIDTH - fm.stringWidth(instruction))/2, 300);
        
        String controls = "Use W/S or Arrow keys to move paddle";
        g.drawString(controls, (GameConfig.SCREEN_WIDTH - fm.stringWidth(controls))/2, 350);
        
        String focus = "Click here first to enable controls";
        g.drawString(focus, (GameConfig.SCREEN_WIDTH - fm.stringWidth(focus))/2, 400);
    }
    
    private void drawGame(Graphics g) {
        // Draw center line
        g.setColor(Color.WHITE);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{10}, 0));
        g2d.drawLine(GameConfig.SCREEN_WIDTH/2, 0, GameConfig.SCREEN_WIDTH/2, GameConfig.SCREEN_HEIGHT);
        
        // Draw game objects
        playerPaddle.paintPaddle(g);
        computerPaddle.paintPaddle(g);
        ball.draw(g);
        
        // Draw scores
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString(String.valueOf(gameManager.getPlayerScore()), GameConfig.SCREEN_WIDTH/2 - 50, 50);
        g.drawString(String.valueOf(gameManager.getPcScore()), GameConfig.SCREEN_WIDTH/2 + 30, 50);
    }
    
    private void drawPaused(Graphics g) {
        g.setColor(Color.YELLOW);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics fm = g.getFontMetrics();
        String pausedText = "PAUSED";
        g.drawString(pausedText, (GameConfig.SCREEN_WIDTH - fm.stringWidth(pausedText))/2, 
                    GameConfig.SCREEN_HEIGHT/2);
    }
    
    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics fm = g.getFontMetrics();
        String gameOverText = gameManager.getWinner();
        g.drawString(gameOverText, (GameConfig.SCREEN_WIDTH - fm.stringWidth(gameOverText))/2, 
                    GameConfig.SCREEN_HEIGHT/2);
        
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        fm = g.getFontMetrics();
        String restartText = "Press R to restart";
        g.drawString(restartText, (GameConfig.SCREEN_WIDTH - fm.stringWidth(restartText))/2, 
                    GameConfig.SCREEN_HEIGHT/2 + 50);
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        System.out.println("Key pressed: " + KeyEvent.getKeyText(key)); // Debug line
        
        switch (gameState) {
            case MENU:
                if (key == KeyEvent.VK_SPACE) {
                    startGame();
                }
                break;
            case PLAYING:
                if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
                    playerPaddle.moveUp();
                    System.out.println("Moving paddle up"); // Debug line
                } else if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
                    playerPaddle.moveDown();
                    System.out.println("Moving paddle down"); // Debug line
                } else if (key == KeyEvent.VK_P) {
                    pauseGame();
                }
                break;
            case PAUSED:
                if (key == KeyEvent.VK_P) {
                    pauseGame();
                }
                break;
            case GAME_OVER:
                if (key == KeyEvent.VK_R) {
                    showMenu();
                }
                break;
        }
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}
    
    @Override
    public void keyReleased(KeyEvent e) {}
}

