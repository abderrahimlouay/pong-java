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
        this.cx = cx;  // horizontal direction/speed
        this.cy = cy;  // vertical direction/speed
        this.color = color;
        this.diameter = diameter;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(position.x, position.y, diameter, diameter);

        // Add highlight for better 3D effect
        g.setColor(Color.PINK);
        g.fillOval(position.x + 2, position.y + 2, diameter / 3, diameter / 3);
    }

    public void moveBall() {
        position.x += cx;
        position.y += cy;
    }

    public void bounceOffEdges(int screenWidth, int screenHeight) {
        // bounce off top and bottom
        if (position.y <= 0 || position.y + diameter >= screenHeight) {
            reverseY();
        }
        // bounce off left and right
        if (position.x <= 0 || position.x + diameter >= screenWidth) {
            reverseX();
        }
    }

    public int getX() {
        return position.x;
    }

    public int getY() {
        return position.y;
    }

    public int getDiameter() {
        return diameter;
    }

    public int getCx() {
        return cx;
    }

    public void setCx(int cx) {
        this.cx = cx;
    }

    public int getCy() {
        return cy;
    }

    public void setCy(int cy) {
        this.cy = cy;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    private void reverseY() {
        cy *= -1;
    }

    private void reverseX() {
        cx *= -1;
    }
}
