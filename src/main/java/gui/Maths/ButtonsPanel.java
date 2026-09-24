/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Maths;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Class representing the 3 buttons at the bottom of the game to interact with the user.
 * @author Florian Manse
 */
public class ButtonsPanel extends JPanel{
    // Attributes
    JButton verify;
    JButton soluce;
    JButton refresh;
    
    // Methods
    public ButtonsPanel(){
        verify = new JButton("Vérifier");
        soluce = new JButton("Solution");
        refresh = new JButton("Nouveau calcul");
        
        this.add(verify);
        this.add(soluce);
        this.add(refresh);
    }

    public JButton getVerifyButton() {
        return verify;
    }

    public void setVerifyButton(JButton verify) {
        this.verify = verify;
    }

    public JButton getSoluceButton() {
        return soluce;
    }

    public void setSoluceButton(JButton soluce) {
        this.soluce = soluce;
    }

    public JButton getRefreshButton() {
        return refresh;
    }

    public void setRefreshButton(JButton refresh) {
        this.refresh = refresh;
    }
    
    
}
