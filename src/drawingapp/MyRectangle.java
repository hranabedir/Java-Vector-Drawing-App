package drawingapp;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Represents a rectangle shape
 * Extends MyShape to draw a rectangle or filled rectangle
 */
public class MyRectangle extends MyShape {
    
    /**
     * Constructor for MyRectangle
     * @param x1 Starting x-coordinate
     * @param y1 Starting y-coordinate
     * @param x2 Ending x-coordinate
     * @param y2 Ending y-coordinate
     * @param color Rectangle color
     * @param filled Whether rectangle should be filled
     */
    public MyRectangle(int x1, int y1, int x2, int y2, Color color, boolean filled) {
        super(x1, y1, x2, y2, color, filled);
    }
    
    /**
     * Draws the rectangle on the graphics context
     * @param g Graphics context
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        int upperLeftX = getUpperLeftX();
        int upperLeftY = getUpperLeftY();
        int width = getWidth();
        int height = getHeight();
        
        if (filled) {
            g.fillRect(upperLeftX, upperLeftY, width, height);
        } else {
            g.drawRect(upperLeftX, upperLeftY, width, height);
        }
    }
}