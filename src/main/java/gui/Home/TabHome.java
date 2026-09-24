/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Home;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

/**
 * Class representing the home panel.
 * @author Florian Manse
 */
public class TabHome extends JPanel{
    
    public TabHome(JTabbedPane parentPanel){
        setTabHome(parentPanel);        
    }
    
    /**
     * Method used to set up the whole home page.
     * @param parentPanel the JTabbedPane where the home page is going to be displayed.
     * @author Florian Manse
     */
    private void setTabHome(JTabbedPane parentPanel){
        
        // Creation of a welcoming message
        JLabel message = new JLabel("Bienvenue sur KidGames !");
        message.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Creation of the buttons to allow user to open new games
        HomeButton drawButton = new HomeButton("Dessin", parentPanel);
        HomeButton mathsButton = new HomeButton("Maths", parentPanel);
        HomeButton quizzButton = new HomeButton("Quizz", parentPanel);
        // Creation of the panel where to put the buttons
        JPanel buttonZone = new JPanel();
        buttonZone.setLayout(new FlowLayout());
        buttonZone.add(drawButton);
        buttonZone.add(mathsButton);
        buttonZone.add(quizzButton);
        // Setting layout and adding every element to a JPanel
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.add(message);
        container.add(Box.createVerticalStrut(15));
        container.add(buttonZone); 
        
        // Setting layout of the TabHome and adding the JPanel where are the elements
        this.setLayout(new GridBagLayout());    // To center the element on X and Y axis
        this.add(container);
    }
}
