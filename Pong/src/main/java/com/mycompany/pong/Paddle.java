package com.mycompany.pong;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class Paddle {
    private int height, width, speed;
    private Color color;
    private Point position;

    // Width of paddle will always be 15 for this app
    static final int PADDLE_WIDTH = 15;

    public Paddle(int x, int y, int height, int speed, Color color) {
        this.height = height;
        this.width = PADDLE_WIDTH;
        this.speed = speed;
        this.color = color;
        this.position = new Point(x, y); // ✅ initialize position
    }

    public void paintPaddle(Graphics g) {
        g.setColor(color);
        g.fillRect(position.x, position.y, width, height); // ✅ fixed order
    }

    public void paddleMove(int moveToY) {
        int centerY = position.y + height / 2; // ✅ fixed

        if (Math.abs(centerY - moveToY) > speed) {
            if (centerY > moveToY) {
                position.y -= speed;
            } else if (centerY < moveToY) {
                position.y += speed;
            }
        }
    }

    public boolean checkCollision(Ball b) {
        // simple bounding box collision
        return (b.getX() < position.x + width &&
                b.getX() + b.getDiameter() > position.x &&
                b.getY() < position.y + height &&
                b.getY() + b.getDiameter() > position.y);
    }
}
