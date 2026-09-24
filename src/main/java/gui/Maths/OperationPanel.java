/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Maths;

import entities.RandomInt;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Class to represent the panel where the random operation is displayed
 * @author Florian Manse
 */
public class OperationPanel extends JPanel{
    // Attributes
    private RandomInt operande1;        
    private RandomInt operande2;
    private String operator;
    private JLabel operationLabel;
    private int result;
    
    // Methods
    public OperationPanel(int difficulty){
        if (difficulty == 1){
            EasyCalcul(); 
        }
        if (difficulty == 2){
            HardCalcul();
        }
        operationLabel.setFont(new Font("Monospaced", Font.BOLD, 100));
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(200, 150));
        this.setLayout(new GridBagLayout());
    }
    
    /**
     * Method to generate a calcul suited for an easy difficulty (only + and -,
     * each operande can't be over 10 and result can only be positive).
     * @author Florian Manse
     */
    private void EasyCalcul(){
        // Get a random int to generate the operator by using it in the switch.
        RandomInt operatorChoice = new RandomInt(0, 1);
        // Create a StringBuilder that will be used to put the operandes 
        // and operator in it for future display.
        StringBuilder operationSB = new StringBuilder();
        switch (operatorChoice.getRandomInt()){
            // Addition 
            case 0 -> {
                operator = "+";
                operande1 = new RandomInt(1, 9);
                operande2 = new RandomInt(1, 9);
                result = operande1.getRandomInt() + operande2.getRandomInt();
            }
            // Subtraction
            case 1 -> {
                operator = "-";
                do{
                    operande1 = new RandomInt(1, 9);
                    operande2 = new RandomInt(1, 9);
                    result = operande1.getRandomInt() - operande2.getRandomInt();
                }while(result<0);
            }
        }
        // Append each element to the string.
        operationSB.append(String.valueOf(operande1.getRandomInt()));
        operationSB.append(" ").append(operator).append(" ");
        operationSB.append(String.valueOf(operande2.getRandomInt()));
        // Put the constructed string in a Label
        operationLabel = new JLabel(operationSB.toString());
        // And finaly put the label in a panel.
        this.add(operationLabel);
    }
    
    /**
     * Method to generate a calcul suited for hard difficulty (allows +, - and x,
     * in case of operator x the operandes can't be over 10, in case of operator
     * + or - the operandes are positives number strictly bellow 1000).
     * @author Florian Manse
     */
    private void HardCalcul(){
        // Get a random int to generate the operator by using it in the switch.
        RandomInt operatorChoice = new RandomInt(0,2);
        // Create a StringBuilder that will be used to put the operandes 
        // and operator in it for future display.
        StringBuilder operationSB = new StringBuilder();
        switch(operatorChoice.getRandomInt()){
            // Addition
            case 0 -> {
                operator = "+";
                operande1 = new RandomInt(1,999);
                operande2 = new RandomInt(1,999);
                result = operande1.getRandomInt() + operande2.getRandomInt();
            }
            // Subtraction
            case 1 -> {
                operator = "-";
                operande1 = new RandomInt(1,999);
                operande2 = new RandomInt(1,999);
                result = operande1.getRandomInt() - operande2.getRandomInt();
            }
            // Multiplication
            case 2 -> {
                operator = "x";
                operande1 = new RandomInt(1,9);
                operande2 = new RandomInt(1,9);
                result = operande1.getRandomInt() * operande2.getRandomInt();
            }
        }
        // Append each element to the string.
        operationSB.append(String.valueOf(operande1.getRandomInt()));
        operationSB.append(" ").append(operator).append(" ");
        operationSB.append(String.valueOf(operande2.getRandomInt()));
        // Put the string in a label
        operationLabel = new JLabel(operationSB.toString());
        // And finaly put the label in a panel.
        this.add(operationLabel);
    }
    
    /**
     * Getter for the result.
     * @return result of the operation.
     * @author Florian Manse
     */
    public int getResult(){
        return result;
    }
}
