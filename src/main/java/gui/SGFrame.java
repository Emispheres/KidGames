/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.BorderLayout;
import java.awt.HeadlessException;
import javax.swing.JFrame;

/**
 *
 * @author Florian Manse
 */
public class SGFrame extends JFrame{
    SGMenu menubar;
    
    public SGFrame() throws HeadlessException{
        // Initialisation of the general frame
        initGui();
        
        // Setup the frame
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Frame behavior when closed
        this.setSize(1000, 700);// Frame size when openned
        this.setLocationRelativeTo(null); // Allignement of the frame (centered on the screen here)
        this.setVisible(true); // Display of the frame
    }
    
    private void initGui() {
        // Setup the layout of the frame
        getContentPane().setLayout(new BorderLayout());
        // Adding menu bar to the frame 
        menubar = new SGMenu(this);
        this.add(menubar, BorderLayout.NORTH);
    }
}
