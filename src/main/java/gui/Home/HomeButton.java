/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Home;

import gui.Draw.TabDraw;
import gui.Maths.TabMaths;
import gui.Quizz.TabQuizz;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JTabbedPane;

/**
 *
 * @author Florian Manse
 */
public class HomeButton extends JButton{
    
    public HomeButton(String text, JTabbedPane parentPanel) {
        this.setText(text);
        this.setPreferredSize(new Dimension(150, 80));
        this.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me) {
                switch (text){
                    case "Dessin" -> {parentPanel.addTab("Dessin", new TabDraw());
                        parentPanel.setSelectedIndex(parentPanel.getTabCount() - 1);}
                    case "Maths" -> {parentPanel.addTab("Maths", new TabMaths());
                        parentPanel.setSelectedIndex(parentPanel.getTabCount() - 1);}
                    case "Quizz" -> {parentPanel.addTab("Quizz", new TabQuizz());
                        parentPanel.setSelectedIndex(parentPanel.getTabCount() - 1);}
                }
            }
            
        });
    }
    
    
}
