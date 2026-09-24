/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Admin;

import dao.Dao;
import entities.Quizz;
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
public class AdminButton extends JButton{
    private int id;
    
    public AdminButton(String text, Dao bdd) {
        this.setText(text);
        this.setPreferredSize(new Dimension(125, 50));
        this.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent me) {
                Quizz quizz = new Quizz();
                switch (text){
                    case "Supprimer" -> bdd.delete(quizz);
                    case "Ajouter" -> bdd.create(quizz);
                    case "Modifier" -> bdd.update(quizz);
                }
            }
        });
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

    
    

