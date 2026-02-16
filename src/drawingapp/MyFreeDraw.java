package drawingapp;
import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

/**
 * Represents a free-hand drawing path
 * Stores multiple points and connects them
 */
public class MyFreeDraw extends MyShape {
    private ArrayList<Integer> xPoints;
    private ArrayList<Integer> yPoints;
    
    /**
     * Constructor for MyFreeDraw
     * @param x1 Starting x-coordinate
     * @param y1 Starting y-coordinate
     * @param color Drawing color
     */
    public MyFreeDraw(int x1, int y1, Color color) {
        super(x1, y1, x1, y1, color, false);
        xPoints = new ArrayList<>();
        yPoints = new ArrayList<>();
        xPoints.add(x1);
        yPoints.add(y1);
    }
    
    /**
     * Adds a point to the drawing path
     * @param x X-coordinate
     * @param y Y-coordinate
     */
    public void addPoint(int x, int y) {
        xPoints.add(x);
        yPoints.add(y);
        x2 = x;  // Update endpoint
        y2 = y;
    }
    
    /**
     * Draws the free-hand path
     * @param g Graphics context
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        for (int i = 0; i < xPoints.size() - 1; i++) {
            g.drawLine(xPoints.get(i), yPoints.get(i), 
                      xPoints.get(i + 1), yPoints.get(i + 1));
        }
    }
}