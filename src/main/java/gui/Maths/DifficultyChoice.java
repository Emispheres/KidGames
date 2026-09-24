/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Maths;

import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

/**
 * Class representing the difficulty choice to allow user to select if he wants
 * an easy or hard operation to solve.
 * @author Florian Manse
 */
public class DifficultyChoice extends JPanel{
    // Attributes
    private JRadioButton jrb1;
    private JRadioButton jrb2;
    
    // Methods
    public DifficultyChoice(){
        jrb1 = new JRadioButton("Facile");
        jrb2 = new JRadioButton("Difficile");
        ButtonGroup bg = new ButtonGroup();
        bg.add(jrb1);
        bg.add(jrb2);
        this.add(jrb1);
        this.add(jrb2);
        jrb1.setSelected(true);
    }
    
    public JRadioButton getEasyBtn(){
        return jrb1;
    }
    
    public JRadioButton getHardBtn(){
        return jrb2;
    }
}
