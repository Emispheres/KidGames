/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import gui.Admin.TabAdmin;
import gui.Draw.TabDraw;
import gui.Maths.TabMaths;
import gui.Quizz.TabQuizz;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

/**
 *
 * @author Florian Manse
 */
public class SGMenu extends JMenuBar{
    private JPanel screenPanel; 
    private JMenu games;
    private JMenuItem draw;
    private JMenuItem maths;
    private JMenuItem quizz;
    private JMenuItem admin;

    public SGMenu(JPanel screenPanel) {
        this.screenPanel = screenPanel;
        this.setMenu();
    }
    
    private void setMenu() {
        games = new JMenu("Jeux");
        draw = new JMenuItem("Dessin");
        maths = new JMenuItem("Maths");
        quizz = new JMenuItem("Quizz");
        admin = new JMenuItem("Admin");
        
        draw.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me) {
                screenPanel.add(new TabDraw());
            }
        });
        
        maths.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me) {
                screenPanel.add(new TabMaths());
            }
        });
        
        quizz.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me) {
                screenPanel.add(new TabQuizz());
            }
        });
        
        draw.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me) {
                screenPanel.add(new TabAdmin());
            }
        });
        
        games.add(draw);
        games.add(maths);
        games.add(quizz);
        this.add(games);
        this.add(admin);
    }
}
    

