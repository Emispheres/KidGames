/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import gui.Home.TabHome;
import java.awt.BorderLayout;
import java.awt.HeadlessException;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

/**
 * Class representing the graphic user interface of the whole app.
 * @author Florian Manse
 */
public class SGFrame extends JFrame{
    // Attributes
    SGMenu menubar;
    JTabbedPane screenZone;
    TabHome homeTab;
    
    public SGFrame() throws HeadlessException{
        // Initialisation of the general frame
        initGui();
        
        // Setup the frame
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Frame behavior when closed
        this.setSize(1000, 700);// Frame size when openned
        this.setLocationRelativeTo(null); // Allignement of the frame (centered on the screen here)
        this.setVisible(true); // Display of the frame
    }
    
    /**
     * Method to set up the whole frame.
     * @author Florian Manse
     */
    private void initGui() {
        // Setup the layout of the frame
        getContentPane().setLayout(new BorderLayout());
        // Adding the zone where the games are going to be displayed
        screenZone = new JTabbedPane();
        this.add(screenZone, BorderLayout.CENTER);
        // Adding menu bar to the frame 
        menubar = new SGMenu(screenZone);
        this.add(menubar, BorderLayout.NORTH);
        // Adding the home page when the application is openned
        homeTab = new TabHome(screenZone);
        screenZone.addTab("Accueil", new ImageIcon("icons/homeIcon.png"), homeTab); 
    }
}


