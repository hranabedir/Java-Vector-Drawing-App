package drawingapp;

import java.awt.*;
import java.io.File;
import javax.swing.*;

/**
 * Main application class for the Simple Drawing Application
 * Creates the GUI frame and manages control panel components
 */
public class DrawingApplication extends JFrame {
    private DrawingPanel drawingPanel;
    private JLabel statusLabel;
    
    /**
     * Constructor to set up the application
     */
    public DrawingApplication() {
        setTitle("Simple Drawing Application - CS2001 Assignment #4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create status bar
        statusLabel = new JLabel("Ready to draw | Select a shape and start drawing");
        statusLabel.setBorder(BorderFactory.createEtchedBorder());
        
        // Create drawing panel
        drawingPanel = new DrawingPanel(statusLabel);
        
        // Create control panel
        JPanel controlPanel = createControlPanel();
        
        // Add components to frame
        add(controlPanel, BorderLayout.NORTH);
        add(drawingPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
        
        // Set frame properties
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    /**
     * Creates the control panel with all GUI controls
     * @return JPanel containing all controls
     */
    private JPanel createControlPanel() {
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controlPanel.setBackground(new Color(240, 240, 240));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Drawing Controls"));
        
        // Shape selection
        JLabel shapeLabel = new JLabel("Shape:");
        ButtonGroup shapeGroup = new ButtonGroup();
        
        JRadioButton lineButton = new JRadioButton("Line", true);
        JRadioButton rectangleButton = new JRadioButton("Rectangle");
        JRadioButton ovalButton = new JRadioButton("Oval");
        JRadioButton penButton = new JRadioButton("Pen");
        
        shapeGroup.add(lineButton);
        shapeGroup.add(rectangleButton);
        shapeGroup.add(ovalButton);
        shapeGroup.add(penButton);
        
        // Add action listeners for shape selection
        lineButton.addActionListener(e -> drawingPanel.setCurrentShapeType("Line"));
        rectangleButton.addActionListener(e -> drawingPanel.setCurrentShapeType("Rectangle"));
        ovalButton.addActionListener(e -> drawingPanel.setCurrentShapeType("Oval"));
        penButton.addActionListener(e -> drawingPanel.setCurrentShapeType("Pen"));
        
        // Add separator
        JSeparator separator1 = new JSeparator(SwingConstants.VERTICAL);
        separator1.setPreferredSize(new Dimension(2, 30));
        
        // Fill checkbox
        JCheckBox fillCheckBox = new JCheckBox("Fill Shape");
        fillCheckBox.addActionListener(e -> drawingPanel.setFilled(fillCheckBox.isSelected()));
        
        // Add separator
        JSeparator separator2 = new JSeparator(SwingConstants.VERTICAL);
        separator2.setPreferredSize(new Dimension(2, 30));
        
        // Color selection buttons
        JLabel colorLabel = new JLabel("Color:");
        JButton blackButton = createColorButton(Color.BLACK, "Black");
        JButton redButton = createColorButton(Color.RED, "Red");
        JButton blueButton = createColorButton(Color.BLUE, "Blue");
        JButton greenButton = createColorButton(Color.GREEN, "Green");
        JButton yellowButton = createColorButton(Color.YELLOW, "Yellow");
        JButton magentaButton = createColorButton(Color.MAGENTA, "Magenta");
        JButton orangeButton = createColorButton(Color.ORANGE, "Orange");
        JButton cyanButton = createColorButton(Color.CYAN, "Cyan");
        JButton pinkButton = createColorButton(Color.PINK, "Pink");
        
        // Color chooser button
        JButton colorChooserButton = new JButton("More Colors...");
        colorChooserButton.addActionListener(e -> {
            Color selectedColor = JColorChooser.showDialog(this, "Choose a Color", Color.BLACK);
            if (selectedColor != null) {
                drawingPanel.setCurrentColor(selectedColor);
            }
        });
        
        // Add separator
        JSeparator separator3 = new JSeparator(SwingConstants.VERTICAL);
        separator3.setPreferredSize(new Dimension(2, 30));
        
        // Action buttons
        JButton undoButton = new JButton("Undo");
        undoButton.addActionListener(e -> drawingPanel.undoLastShape());
        
        JButton clearButton = new JButton("Clear All");
        clearButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear all shapes?",
                "Confirm Clear",
                JOptionPane.YES_NO_OPTION
            );
            if (confirm == JOptionPane.YES_OPTION) {
                drawingPanel.clearDrawing();
            }
        });
        
        // NEW: Save Image button
        JButton saveButton = new JButton("Save Image");
        saveButton.addActionListener(e -> saveDrawingAsImage());
        
        // Add all components to control panel
        controlPanel.add(shapeLabel);
        controlPanel.add(lineButton);
        controlPanel.add(rectangleButton);
        controlPanel.add(ovalButton);
        controlPanel.add(penButton);
        controlPanel.add(separator1);
        controlPanel.add(fillCheckBox);
        controlPanel.add(separator2);
        controlPanel.add(colorLabel);
        controlPanel.add(blackButton);
        controlPanel.add(redButton);
        controlPanel.add(blueButton);
        controlPanel.add(greenButton);
        controlPanel.add(yellowButton);
        controlPanel.add(magentaButton);
        controlPanel.add(orangeButton);
        controlPanel.add(cyanButton);
        controlPanel.add(pinkButton);
        controlPanel.add(colorChooserButton);
        controlPanel.add(separator3);
        controlPanel.add(undoButton);
        controlPanel.add(clearButton);
        controlPanel.add(saveButton);  // NEW: Add save button
        
        return controlPanel;
    }
    
    /**
     * Creates a color button with specified color
     * @param color Button color
     * @param tooltip Tooltip text
     * @return JButton with color
     */
    private JButton createColorButton(Color color, String tooltip) {
        JButton button = new JButton();
        button.setPreferredSize(new Dimension(30, 30));
        button.setBackground(color);
        button.setToolTipText(tooltip);
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        button.addActionListener(e -> drawingPanel.setCurrentColor(color));
        return button;
    }
    
    /**
     * Opens a file chooser and saves the drawing as a PNG image
     */
    private void saveDrawingAsImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Drawing As");
        
        // Set default filename with timestamp
        String defaultName = "drawing_" + System.currentTimeMillis() + ".png";
        fileChooser.setSelectedFile(new File(defaultName));
        
        // Add file filter for PNG files
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                return f.isDirectory() || f.getName().toLowerCase().endsWith(".png");
            }
            
            @Override
            public String getDescription() {
                return "PNG Images (*.png)";
            }
        });
        
        // Show save dialog
        int result = fileChooser.showSaveDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            
            // Ensure .png extension
            if (!file.getName().toLowerCase().endsWith(".png")) {
                file = new File(file.getAbsolutePath() + ".png");
            }
            
            // Save the image
            boolean success = drawingPanel.saveAsImage(file);
            
            if (success) {
                JOptionPane.showMessageDialog(
                    this,
                    "Drawing saved successfully to:\n" + file.getAbsolutePath(),
                    "Save Successful",
                    JOptionPane.INFORMATION_MESSAGE
                );
                statusLabel.setText("Image saved: " + file.getName());
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Failed to save the drawing.",
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
    
    /**
     * Main method to launch the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Use SwingUtilities to ensure thread safety
        SwingUtilities.invokeLater(() -> new DrawingApplication());
    }
}

