/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pong;

import javax.swing.JFrame;

/**
 *
 * @author abderrahim
 */
public class GameFrame extends JFrame{
    
    public GameFrame () {
        this.add(new GamePanel());
        this.setTitle("Snake Game");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack(); // sizes frame to fit panel
        this.setLocationRelativeTo(null); // center on screen
        this.setVisible(true);
    }
    
}
