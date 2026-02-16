package drawingapp;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Represents an oval/circle shape
 * Extends MyShape to draw an oval or filled oval
 */
public class MyOval extends MyShape {
    
    /**
     * Constructor for MyOval
     * @param x1 Starting x-coordinate
     * @param y1 Starting y-coordinate
     * @param x2 Ending x-coordinate
     * @param y2 Ending y-coordinate
     * @param color Oval color
     * @param filled Whether oval should be filled
     */
    public MyOval(int x1, int y1, int x2, int y2, Color color, boolean filled) {
        super(x1, y1, x2, y2, color, filled);
    }
    
    /**
     * Draws the oval on the graphics context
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
            g.fillOval(upperLeftX, upperLeftY, width, height);
        } else {
            g.drawOval(upperLeftX, upperLeftY, width, height);
        }
    }
}