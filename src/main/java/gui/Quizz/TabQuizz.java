/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Quizz;

import gui.Draw.DrawArea;
import gui.Maths.OperationPanel;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.ChangeEvent;

/**
 *
 * @author Emile Dzawa,Florian Manse
 */
public class TabQuizz extends JPanel implements ActionListener{
    
    private QuestionArea questionZone;
    private ButtonArea buttons;
    private DifficultyChoice difficultyChoice;
    
    JRadioButton jrbEasy ;
    JRadioButton jrbHard ;
    
    JPanel QR;
    JButton verify;
    JButton soluce;
    JButton refresh;
    
    int difficulty = 1;
    

    public TabQuizz() {
        
        this.setLayout(new BorderLayout());
        
        QR = new JPanel();
        QR.setLayout(new BoxLayout(QR, BoxLayout.Y_AXIS));
        
        this.questionZone = new QuestionArea(difficulty);
        this.buttons = new ButtonArea();
        this.difficultyChoice = new DifficultyChoice();
        
        jrbEasy = difficultyChoice.getEasyBtn();
        jrbHard = difficultyChoice.getHardBtn();
        
        jrbEasy.addActionListener(e -> eventRefresh());
        jrbHard.addActionListener(e -> eventRefresh());
        
        QR.add(questionZone);
        
        verify = buttons.getVerifyButton();
        soluce = buttons.getSoluceButton();
        refresh = buttons.getRefreshButton();
        
        verify.addActionListener(this);
        soluce.addActionListener(this);
        refresh.addActionListener(this);
        
        QR.setBackground(Color.WHITE);
        this.add(QR, BorderLayout.CENTER);
        this.add(this.buttons, BorderLayout.SOUTH);
        this.add(this.difficultyChoice, BorderLayout.NORTH);
        
    }
    
 private void eventRefresh() {
        JRadioButton jrbEasy = difficultyChoice.getEasyBtn();
        JRadioButton jrbHard = difficultyChoice.getHardBtn();
        
        if (jrbEasy.isSelected()) {
            System.out.println("easy");
            this.difficulty = 1;
            this.remove(QR);
            QR = new JPanel();
            QR.setLayout(new BoxLayout(QR, BoxLayout.Y_AXIS));
            questionZone = new QuestionArea(1);
            QR.add(questionZone);
            this.add(QR, BorderLayout.CENTER);
            QR.repaint();
            QR.revalidate();
        }
        if (jrbHard.isSelected()) {
            System.out.println("hard");
            this.difficulty = 2;
            this.remove(QR);
            QR = new JPanel();
            QR.setLayout(new BoxLayout(QR, BoxLayout.Y_AXIS));
            questionZone = new QuestionArea(2);
            QR.add(questionZone);
            this.add(QR, BorderLayout.CENTER);
            QR.repaint();
            QR.revalidate();
        }
    }
 
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource() == verify) {
            
            questionZone.CheckResponse();

        }
        
        if(e.getSource() == soluce) {
            
            questionZone.eventSoluce();

        }
        
        if(e.getSource() == refresh) {
            
            eventRefresh();
        }
        
       
    }
    
    
}
