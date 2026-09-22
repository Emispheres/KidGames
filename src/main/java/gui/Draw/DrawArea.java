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

    private int x = 0, y = 0;
    private final JLabel label = new JLabel();
    private JPanel dessin = new JPanel();
    
    private Color mouseColor = Color.black;
    private BasicStroke stroke = new BasicStroke(1);
    
    public DrawArea(){
        
       // Définition du layout principal du panneau de l'onglet
        this.setLayout(new BorderLayout());

        dessin.setBackground(Color.white);

        // On écoute les clics directement sur la zone de dessin
        dessin.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                x = e.getX();
                y = e.getY();
                setLabel(x, y);
                
            }
        });

        // On écoute le déplacement de la souris sur la zone de dessin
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

        // Ajout des éléments au panneau courant (this)
        this.add(label, BorderLayout.SOUTH);
        this.add(dessin, BorderLayout.CENTER);
    }
    
    private void setLabel(int x, int y) {
        label.setText("x=" + x + ", y=" + y);
    }
    
    public void effacer() {
        this.repaint();
    }
    
    public void setColor(Color color) {
        this.mouseColor = color; 
    }
    
    public void setLength(BasicStroke stroke) {
        this.stroke = stroke;
    }
    
}
