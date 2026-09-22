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
 *
 * @author Florian Manse
 */
public class InputPanel extends JPanel{
    JTextField answer;
    
    public InputPanel(){
        JLabel answ = new JLabel("Réponse : ");
        answ.setFont(new Font("Monospaced", Font.PLAIN, 35));
        this.add(answ);
        
        answer = new JTextField();
        answer.setPreferredSize(new Dimension(300, 60));
        answer.setFont(new Font("Monospaced", Font.BOLD, 35));
        this.add(answer);
    }
    
    public int getAnswer(){
        String answerStr = answer.getText();
        try{
            int value = Integer.parseInt(answerStr.trim());
            return value;
        } catch(NumberFormatException ex){
            throw ex;
        }
    }
    
    public JTextField getInputArea(){
        return answer;
    }
}
