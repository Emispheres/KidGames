/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Draw;

import java.awt.*;
import java.awt.event.*;
import java.util.Hashtable;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
    

/**
 *
 * @author Emile Dzawa
 */

public class ToolBar extends JToolBar implements ActionListener, ChangeListener{
    
    private JButton btnEffacer;
    private JButton btnColor;
    private DrawArea ardoise;
    private JSlider sliderLength;
    
    
    public ToolBar(DrawArea ardoise) {
        
        // Link to the drawing area
        this.ardoise = ardoise;
        
        // Erase button
        btnEffacer = new JButton("Tout effacer");
        // Color button
        btnColor = new JButton("Couleurs");
        // Slider for length
        sliderLength = new JSlider(1, 10, 1);
        sliderLength.setMaximumSize(new Dimension(200,60));
        // Show only min and max values as labels
        Hashtable<Integer, JLabel> labelTable = new Hashtable<>();
        labelTable.put(1, new JLabel("1"));
        labelTable.put(10, new JLabel("10"));
        
        sliderLength.setLabelTable(labelTable);
        sliderLength.setPaintLabels(true);
        sliderLength.setPaintTicks(true);
        
        // Events
        btnEffacer.addActionListener(e-> ardoise.effacer());
        btnColor.addActionListener(this);
        sliderLength.addChangeListener(this);
        
        this.add(btnEffacer);
        this.addSeparator();
        this.add(btnColor);
        this.addSeparator();
        this.add(sliderLength);
    }
    
    public void actionPerformed(ActionEvent e) {
        
        
        if(e.getSource() == btnColor) {
            
            Color color = JColorChooser.showDialog(null, "Choisis une couleur 👨‍🎨​", Color.black);
            if (color != null) {
                ardoise.setColor(color); 
            }
        }
        
    }
    
    public void stateChanged(ChangeEvent e ) {
        
        if(e.getSource() == sliderLength){
            BasicStroke stroke = new BasicStroke(sliderLength.getValue());
            ardoise.setLength(stroke);
        }
        
    }
    
}
