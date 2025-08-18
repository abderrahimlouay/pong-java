package com.mycompany.pong;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class Paddle {
    private int height, width, speed;
    private Color color;
    private Point position;
    static final int PADDLE_WIDTH = 15;
    
    public Paddle(int x, int y, int height, int speed, Color color) {
        this.height = height;
        this.width = PADDLE_WIDTH;
        this.speed = speed;
        this.color = color;
        this.position = new Point(x, y);
    }
    
    public void paintPaddle(Graphics g) {
        g.setColor(color);
        g.fillRect(position.x, position.y, width, height);
    }
    
    public void paddleMove(int moveToY) {
        // Constrain paddle within screen bounds
        if (moveToY < 0) moveToY = 0;
        if (moveToY > GameConfig.SCREEN_HEIGHT - height) {
            moveToY = GameConfig.SCREEN_HEIGHT - height;
        }
        
        int centerY = position.y + height / 2;
        if (Math.abs(centerY - moveToY) > speed) {
            if (centerY > moveToY) {
                position.y -= speed;
            } else if (centerY < moveToY) {
                position.y += speed;
            }
        }
    }
    
    public void moveUp() {
        position.y -= speed;
        // Keep paddle within screen bounds
        if (position.y < 0) {
            position.y = 0;
        }
    }
    
    public void moveDown() {
        position.y += speed;
        // Keep paddle within screen bounds
        if (position.y + height > GameConfig.SCREEN_HEIGHT) {
            position.y = GameConfig.SCREEN_HEIGHT - height;
        }
    }
    
    public boolean checkCollision(Ball b) {
        return (b.getX() < position.x + width &&
                b.getX() + b.getDiameter() > position.x &&
                b.getY() < position.y + height &&
                b.getY() + b.getDiameter() > position.y);
    }
    
    public int getY() { return position.y; }
}

// Point.java (if not using java.awt.Point)


