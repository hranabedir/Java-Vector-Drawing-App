package drawingapp;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Represents a line shape
 * Extends MyShape to draw a line between two points
 */
public class MyLine extends MyShape {
    
    /**
     * Constructor for MyLine
     * @param x1 Starting x-coordinate
     * @param y1 Starting y-coordinate
     * @param x2 Ending x-coordinate
     * @param y2 Ending y-coordinate
     * @param color Line color
     */
    public MyLine(int x1, int y1, int x2, int y2, Color color) {
        super(x1, y1, x2, y2, color, false);
    }
    
    /**
     * Draws the line on the graphics context
     * @param g Graphics context
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        g.drawLine(x1, y1, x2, y2);
    }
}