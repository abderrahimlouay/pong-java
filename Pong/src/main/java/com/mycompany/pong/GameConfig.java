/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pong;

/**
 *
 * @author abderrahim
 */
public class GameConfig {
    public static final int SCREEN_WIDTH = 600;
    public static final int SCREEN_HEIGHT = 600;
    public static final int UNIT_SIZE = 25;
    public static final int GAME_UNITS = (SCREEN_WIDTH * SCREEN_HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    public static final int INITIAL_DELAY = 120;
    public static final int MIN_DELAY = 50;
    public static final int DELAY_DECREASE = 5;
    public static final int INITIAL_BODY_PARTS = 3;
    public static final boolean SHOW_GRID = false;
}
