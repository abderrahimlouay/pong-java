package com.mycompany.pong;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

public class Ball {
    private Point position;
    private int cx, cy, speed;
    private Color color;
    private int diameter;
    
    public Ball(int x, int y, int speed, int cx, int cy, Color color, int diameter) {
        this.position = new Point(x, y);
        this.speed = speed;
        this.cx = cx;
        this.cy = cy;
        this.color = color;
        this.diameter = diameter;
    }
    
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(position.x, position.y, diameter, diameter);
        g.setColor(Color.PINK);
        g.fillOval(position.x + 2, position.y + 2, diameter / 3, diameter / 3);
    }
    
    public void moveBall() {
        position.x += cx;
        position.y += cy;
    }
    
    public void bounceOffEdges(int screenWidth, int screenHeight) {
        if (position.y <= 0 || position.y + diameter >= screenHeight) {
            reverseY();
        }
        if (position.x <= 0 || position.x + diameter >= screenWidth) {
            reverseX();
        }
    }
    
    public void reset(int x, int y) {
        position.x = x;
        position.y = y;
        cx = Math.random() > 0.5 ? speed : -speed;
        cy = (int)(Math.random() * 6 - 3); // Random vertical direction
    }
    
    // Getters and setters
    public int getX() { return position.x; }
    public int getY() { return position.y; }
    public int getDiameter() { return diameter; }
    public int getCx() { return cx; }
    public void setCx(int cx) { this.cx = cx; }
    public int getCy() { return cy; }
    public void setCy(int cy) { this.cy = cy; }
    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }
    
    public void reverseY() { cy *= -1; }
    public void reverseX() { cx *= -1; }
}

