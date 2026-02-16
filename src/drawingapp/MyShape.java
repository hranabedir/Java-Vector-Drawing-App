package drawingapp;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Abstract base class for all drawable shapes
 * Defines common properties and behavior for geometric shapes
 */
public abstract class MyShape {
    // Protected fields for coordinates and color
    protected int x1, y1, x2, y2;
    protected Color color;
    protected boolean filled;
    
    /**
     * Constructor to initialize a shape with coordinates and color
     * @param x1 Starting x-coordinate
     * @param y1 Starting y-coordinate
     * @param x2 Ending x-coordinate
     * @param y2 Ending y-coordinate
     * @param color Shape color
     * @param filled Whether shape should be filled
     */
    public MyShape(int x1, int y1, int x2, int y2, Color color, boolean filled) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.color = color;
        this.filled = filled;
    }
    
    // Getters
    public int getX1() { return x1; }
    public int getY1() { return y1; }
    public int getX2() { return x2; }
    public int getY2() { return y2; }
    public Color getColor() { return color; }
    public boolean isFilled() { return filled; }
    
    // Setters
    public void setX1(int x1) { this.x1 = x1; }
    public void setY1(int y1) { this.y1 = y1; }
    public void setX2(int x2) { this.x2 = x2; }
    public void setY2(int y2) { this.y2 = y2; }
    public void setColor(Color color) { this.color = color; }
    public void setFilled(boolean filled) { this.filled = filled; }
    
    /**
     * Abstract method to draw the shape
     * Must be implemented by all subclasses
     * @param g Graphics context for drawing
     */
    public abstract void draw(Graphics g);
    
    /**
     * Helper method to get upper-left x coordinate
     * @return Minimum x value
     */
    protected int getUpperLeftX() {
        return Math.min(x1, x2);
    }
    
    /**
     * Helper method to get upper-left y coordinate
     * @return Minimum y value
     */
    protected int getUpperLeftY() {
        return Math.min(y1, y2);
    }
    
    /**
     * Helper method to get width
     * @return Absolute width
     */
    protected int getWidth() {
        return Math.abs(x2 - x1);
    }
    
    /**
     * Helper method to get height
     * @return Absolute height
     */
    protected int getHeight() {
        return Math.abs(y2 - y1);
    }
}