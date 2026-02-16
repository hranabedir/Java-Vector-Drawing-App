package drawingapp;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

/**
 * Custom JPanel that serves as the drawing canvas
 * Handles mouse events and manages the collection of shapes
 */
public class DrawingPanel extends JPanel {
    private ArrayList<MyShape> shapes;
    private MyShape currentShape;
    private String currentShapeType;
    private Color currentColor;
    private boolean isFilled;
    private JLabel statusLabel;
    
    /**
     * Constructor for DrawPanel
     * Initializes the drawing canvas and event listeners
     * @param statusLabel Reference to status bar label for coordinate display
     */
    public DrawingPanel(JLabel statusLabel) {
        this.statusLabel = statusLabel;
        shapes = new ArrayList<>();
        currentShapeType = "Line";
        currentColor = Color.BLACK;
        isFilled = false;
        
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(800, 600));
        
        // Add mouse listeners
        MouseHandler mouseHandler = new MouseHandler();
        addMouseListener(mouseHandler);
        addMouseMotionListener(mouseHandler);
    }
    
    /**
     * Override paintComponent to draw all shapes
     * @param g Graphics context
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Draw all saved shapes
        for (MyShape shape : shapes) {
            shape.draw(g);
        }
        
        // Draw current shape being dragged
        if (currentShape != null) {
            currentShape.draw(g);
        }
    }
    
    /**
     * Sets the current shape type to draw
     * @param shapeType Type of shape ("Line", "Rectangle", "Oval", "Pen")
     */
    public void setCurrentShapeType(String shapeType) {
        this.currentShapeType = shapeType;
    }
    
    /**
     * Sets the current drawing color
     * @param color Color to use for new shapes
     */
    public void setCurrentColor(Color color) {
        this.currentColor = color;
    }
    
    /**
     * Sets whether shapes should be filled
     * @param filled True for filled shapes, false for outline
     */
    public void setFilled(boolean filled) {
        this.isFilled = filled;
    }
    
    /**
     * Clears all shapes from the canvas
     */
    public void clearDrawing() {
        shapes.clear();
        currentShape = null;
        repaint();
    }
    
    /**
     * Removes the last drawn shape (Undo functionality)
     */
    public void undoLastShape() {
        if (!shapes.isEmpty()) {
            shapes.remove(shapes.size() - 1);
            repaint();
        }
    }
    
    /**
     * Returns the number of shapes on the canvas
     * @return Number of shapes
     */
    public int getShapeCount() {
        return shapes.size();
    }
    
    /**
     * Saves the current drawing as a PNG image
     * @param file File to save to
     * @return true if successful, false otherwise
     */
    public boolean saveAsImage(java.io.File file) {
        try {
            // Create a BufferedImage with the panel's dimensions
            java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(
                getWidth(), getHeight(), java.awt.image.BufferedImage.TYPE_INT_RGB
            );
            
            // Get graphics context and draw everything
            java.awt.Graphics2D g2d = image.createGraphics();
            paint(g2d);  // This calls paintComponent and draws all shapes
            g2d.dispose();
            
            // Write to file as PNG
            javax.imageio.ImageIO.write(image, "PNG", file);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
    
    /**
     * Inner class to handle mouse events
     */
    private class MouseHandler extends MouseAdapter {
        private int startX, startY;
        
        @Override
        public void mousePressed(MouseEvent e) {
            startX = e.getX();
            startY = e.getY();
            
            // For pen tool, create the shape immediately
            if (currentShapeType.equals("Pen")) {
                currentShape = new MyFreeDraw(startX, startY, currentColor);
            }
            
            updateStatusLabel(startX, startY);
        }
        
        @Override
        public void mouseDragged(MouseEvent e) {
            int currentX = e.getX();
            int currentY = e.getY();
            
            // Pen tool: add points continuously
            if (currentShapeType.equals("Pen") && currentShape instanceof MyFreeDraw) {
                ((MyFreeDraw) currentShape).addPoint(currentX, currentY);
            } else {
                // Other shapes: preview mode
                currentShape = createShape(startX, startY, currentX, currentY);
            }
            
            updateStatusLabel(currentX, currentY);
            repaint();
        }
        
        @Override
        public void mouseReleased(MouseEvent e) {
            int endX = e.getX();
            int endY = e.getY();
            
            // For pen, the shape is already built during drag
            if (currentShapeType.equals("Pen")) {
                if (currentShape != null) {
                    shapes.add(currentShape);
                    currentShape = null;
                }
            } else {
                // For other shapes, create final shape
                MyShape finalShape = createShape(startX, startY, endX, endY);
                shapes.add(finalShape);
                currentShape = null;
            }
            
            updateStatusLabel(endX, endY);
            repaint();
        }
        
        @Override
        public void mouseMoved(MouseEvent e) {
            updateStatusLabel(e.getX(), e.getY());
        }
        
        /**
         * Factory method to create shapes based on current type
         */
        private MyShape createShape(int x1, int y1, int x2, int y2) {
            switch (currentShapeType) {
                case "Line":
                    return new MyLine(x1, y1, x2, y2, currentColor);
                case "Rectangle":
                    return new MyRectangle(x1, y1, x2, y2, currentColor, isFilled);
                case "Oval":
                    return new MyOval(x1, y1, x2, y2, currentColor, isFilled);
                case "Pen":
                    return new MyFreeDraw(x1, y1, currentColor);
                default:
                    return new MyLine(x1, y1, x2, y2, currentColor);
            }
        }
        
        /**
         * Updates the status bar with current coordinates
         */
        private void updateStatusLabel(int x, int y) {
            if (statusLabel != null) {
                statusLabel.setText(String.format("Coordinates: (%d, %d) | Shape: %s | Shapes: %d", 
                    x, y, currentShapeType, shapes.size()));
            }
        }
    }
}