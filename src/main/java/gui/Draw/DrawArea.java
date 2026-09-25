/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Draw;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 *
 * @author Emile Dzawa
 */
public class DrawArea extends JPanel {

    // Current cursor position
    private int x = 0, y = 0;

    // Label displaying the current mouse coordinates
    private final JLabel label = new JLabel();

    // The actual drawing surface
    private JPanel dessin = new JPanel();

    // Current brush color
    private Color mouseColor = Color.black;

    // Current brush stroke (thickness/style)
    private BasicStroke stroke = new BasicStroke(1);

    public DrawArea() {

        // Set the main layout for this panel
        this.setLayout(new BorderLayout());

        dessin.setBackground(Color.white);

        // Listen for mouse clicks directly on the drawing area
        dessin.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                x = e.getX();
                y = e.getY();
                setLabel(x, y);

            }
        });

        // Listen for mouse movement (dragging) on the drawing area
        dessin.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                Graphics2D g = (Graphics2D) dessin.getGraphics();
                g.setColor(mouseColor);
                g.setStroke(stroke);
                g.drawLine(x, y, e.getX(), e.getY());

                x = e.getX();
                y = e.getY();
                setLabel(x, y);
            }
        });

        setLabel(x, y);

        // Add components to the current panel (this)
        this.add(label, BorderLayout.SOUTH);
        this.add(dessin, BorderLayout.CENTER);
    }

    // Update the label text with the given coordinates
    private void setLabel(int x, int y) {
        label.setText("x=" + x + ", y=" + y);
    }

    // Clear the drawing area
    public void effacer() {
        this.repaint();
    }

    // Set the brush color
    public void setColor(Color color) {
        this.mouseColor = color;
    }

    // Set the brush stroke (thickness/style)
    public void setLength(BasicStroke stroke) {
        this.stroke = stroke;
    }

}