/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Home;

import gui.Draw.TabDraw;
import gui.Maths.TabMaths;
import gui.Quizz.TabQuizz;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JPanel;

/**
 *
 * @author Florian Manse
 */
public class HomeButtons extends JButton{
    JPanel parentPanel;
    
    public HomeButtons(String text) {
        this.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me) {
                switch (text){
                    case "Dessin":
                        parentPanel.add(new TabDraw());
                        break;
                    case "Maths" :
                        parentPanel.add(new TabMaths());
                        break;
                    case "Quizz" :
                        parentPanel.add(new TabQuizz());
                }
                
            }
        });
    }
    
    
}
