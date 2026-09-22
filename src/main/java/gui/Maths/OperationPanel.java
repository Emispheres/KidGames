/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Maths;

import entities.RandomInt;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Florian Manse
 */
public class OperationPanel extends JPanel{
    RandomInt operande1;
    RandomInt operande2;
    String operator;
    
    public OperationPanel(int difficulty){
        JLabel diff = new JLabel(String.valueOf(difficulty));
        this.add(diff);
    }
}
