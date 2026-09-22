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
 *
 * @author Florian Manse
 */
public class OperationPanel extends JPanel{
    private RandomInt operande1;
    private RandomInt operande2;
    private String operator;
    private JLabel operationLabel;
    private int result;
    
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
    
    private void EasyCalcul(){
        RandomInt operatorChoice = new RandomInt(0, 1);
        StringBuilder operationSB = new StringBuilder();
        switch (operatorChoice.getRandomInt()){
            case 0 -> {
                operator = "+";
                operande1 = new RandomInt(1, 9);
                operande2 = new RandomInt(1, 9);
                result = operande1.getRandomInt() + operande2.getRandomInt();
            }
            case 1 -> {
                operator = "-";
                do{
                    operande1 = new RandomInt(1, 9);
                    operande2 = new RandomInt(1, 9);
                    result = operande1.getRandomInt() - operande2.getRandomInt();
                }while(result<0);
            }
        }
        operationSB.append(String.valueOf(operande1.getRandomInt()));
        operationSB.append(" ").append(operator).append(" ");
        operationSB.append(String.valueOf(operande2.getRandomInt()));
        operationLabel = new JLabel(operationSB.toString());
        this.add(operationLabel);
    }
    
    private void HardCalcul(){
        RandomInt operatorChoice = new RandomInt(0,2);
        StringBuilder operationSB = new StringBuilder();
        switch(operatorChoice.getRandomInt()){
            case 0 -> {
                operator = "+";
                operande1 = new RandomInt(1,999);
                operande2 = new RandomInt(1,999);
                result = operande1.getRandomInt() + operande2.getRandomInt();
            }
            case 1 -> {
                operator = "-";
                operande1 = new RandomInt(1,999);
                operande2 = new RandomInt(1,999);
                result = operande1.getRandomInt() - operande2.getRandomInt();
            }
            case 2 -> {
                operator = "x";
                operande1 = new RandomInt(1,9);
                operande2 = new RandomInt(1,9);
                result = operande1.getRandomInt() * operande2.getRandomInt();
            }
        }
        operationSB.append(String.valueOf(operande1.getRandomInt()));
        operationSB.append(" ").append(operator).append(" ");
        operationSB.append(String.valueOf(operande2.getRandomInt()));
        operationLabel = new JLabel(operationSB.toString());
        this.add(operationLabel);
    }
    
    public int getResult(){
        return result;
    }
}
