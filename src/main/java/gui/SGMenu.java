/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import gui.Admin.TabAdmin;
import gui.Draw.TabDraw;
import gui.Maths.TabMaths;
import gui.Quizz.TabQuizz;
import hashedPwd.AdminLoginPopup;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTabbedPane;

/**
 * Class representing the MenuBar of the app.
 * @author Florian Manse
 */
public class SGMenu extends JMenuBar {
    // Attributes
    private JMenu games;
    private JMenuItem draw;
    private JMenuItem maths;
    private JMenuItem quizz;
    private JMenuItem admin;

    public SGMenu(JTabbedPane screenPanel) {
        this.setMenu(screenPanel);
    }

    /**
     * Method used to set up the whole menu bar
     * @param screenPanel JTabbedPane where to open the new tabs when needed.
     * @author Florian Manse
     */
    private void setMenu(JTabbedPane screenPanel) {
        games = new JMenu("Jeux");
        draw = new JMenuItem("Dessin");
        maths = new JMenuItem("Maths");
        quizz = new JMenuItem("Quizz");
        admin = new JMenuItem("Admin");

        // Adding events on each Menu Items to open a new tab and focus it.
        draw.addActionListener(e -> {
            screenPanel.addTab("Dessin", new ImageIcon("icons/drawIcon.png"), new TabDraw());
            screenPanel.setSelectedIndex(screenPanel.getTabCount() - 1);
        });

        maths.addActionListener(e -> {
            screenPanel.addTab("Maths", new ImageIcon("icons/mathsIcon.png"), new TabMaths());
            screenPanel.setSelectedIndex(screenPanel.getTabCount() - 1);
        });

        quizz.addActionListener(e -> {
            screenPanel.addTab("Quizz", new ImageIcon("icons/quizzIcon.png"), new TabQuizz());
            screenPanel.setSelectedIndex(screenPanel.getTabCount() - 1);
        });

        admin.addActionListener(e -> {
            // Ask for the admin password and if correct open a new AdminTab
            if (AdminLoginPopup.askAdminPassword(screenPanel)) {
                screenPanel.addTab("Admin", new ImageIcon("icons/adminIcon.png"), new TabAdmin());
                screenPanel.setSelectedIndex(screenPanel.getTabCount() - 1);
            } else {
                // If incorrect display an error popup
                JOptionPane.showMessageDialog(
                        screenPanel, 
                        "Connexion refusée.", 
                        "Erreur", 
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Add everything to the menu bar
        games.add(draw);
        games.add(maths);
        games.add(quizz);
        this.add(games);
        this.add(admin);
    }
}
