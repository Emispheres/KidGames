/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Quizz;

import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

// Modify the difficulty
public class DifficultyChoice extends JPanel{
    
    
    private JRadioButton easyButton;
    private JRadioButton hardButton;
    
    public DifficultyChoice(){
        
        
        easyButton = new JRadioButton("Facile");
        hardButton = new JRadioButton("Difficile");
        ButtonGroup bg = new ButtonGroup();
        bg.add(easyButton);
        bg.add(hardButton);
        this.add(easyButton);
        this.add(hardButton);
        easyButton.setSelected(true);
        
    }
    
    public JRadioButton getEasyBtn(){
        return easyButton;
    }
    
    public JRadioButton getHardBtn(){
        return hardButton;
    }
}
