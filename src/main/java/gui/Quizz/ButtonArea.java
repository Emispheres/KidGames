/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Quizz;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 *
 * @author Emile Dzawa
 */

// The different button on bottom page
public class ButtonArea extends JPanel {
    
    public JButton verify;
    public JButton soluce;
    public JButton refresh;
    
    public ButtonArea () {
        verify = new JButton("Verifier");
        soluce = new JButton("Solution");
        refresh = new JButton("Nouvelle Question");
        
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
