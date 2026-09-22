/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Maths;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

/**
 *
 * @author Florian Manse
 */
public class TabMaths extends JPanel{
    DifficultyChoice difficultyBtns;
    OperationPanel operationZone;
    int difficulty = 1;
    
    public TabMaths(){
        setTabMaths();
    }
    
    private void setTabMaths(){
        // Layout of the panel
        this.setLayout(new BorderLayout());
        // Adding difficulty buttons north of the panel
        setDifficultyButtons();
        this.add(difficultyBtns, BorderLayout.NORTH);
        operationZone = new OperationPanel(difficulty);
        this.add(operationZone, BorderLayout.CENTER);
    }
    
    private void setDifficultyButtons(){
        difficultyBtns = new DifficultyChoice();
        JRadioButton jrbEasy = difficultyBtns.getEasyBtn();
        JRadioButton jrbHard = difficultyBtns.getHardBtn();
        jrbEasy.addActionListener((e) -> { 
            if (jrbEasy.isSelected()){
                this.difficulty = 1;
                remove(operationZone);
                this.operationZone = new OperationPanel(difficulty);
                this.add(operationZone, BorderLayout.CENTER);
                this.repaint();
                this.revalidate();
            }
                
        });
        jrbHard.addActionListener((e) -> {
            if (jrbHard.isSelected()){
                this.difficulty = 2;
                this.remove(operationZone);
                this.operationZone = new OperationPanel(difficulty);
                this.add(operationZone, BorderLayout.CENTER);
                this.repaint();
                this.revalidate();
            }
        });
    }
    
    public int getDifficulty(){
        return difficulty;
    }
    
    
}
