/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Maths;

import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Class representing the input where the user write down his answer.
 * @author Florian Manse
 */
public class InputPanel extends JPanel{
    // Attribute
    JTextField answer;
    
    // Methods
    public InputPanel(){
        JLabel answ = new JLabel("Réponse : ");
        answ.setFont(new Font("Monospaced", Font.PLAIN, 35));
        this.add(answ);
        
        answer = new JTextField();
        answer.setPreferredSize(new Dimension(300, 60));
        answer.setFont(new Font("Monospaced", Font.BOLD, 35));
        this.add(answer);
    }
    
    /**
     * Method to get the user's answer formated as an int
     * @return the user's answers formated as an int
     * @throws NumberFormatException
     * @author Florian Manse
     */
    public int getAnswer() throws NumberFormatException{
        // Get the answer as a String
        String answerStr = answer.getText();
        try{
            // Clean up the string and try to convert it into an int then return it
            int value = Integer.parseInt(answerStr.trim());
            return value;
        } catch(NumberFormatException ex){
            // This will be catch later down the line to display an error popup
            throw ex;
        }
    }
    
    public JTextField getInputArea(){
        return answer;
    }
}
