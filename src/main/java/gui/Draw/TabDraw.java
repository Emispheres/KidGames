package gui.Draw;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 *
 * @author Florian Manse
 */
public class TabDraw extends JPanel {
        
    private DrawArea classDraw;
    private ToolBar classTool; 
    
    public TabDraw() {
        
        // 1. Définir le layout de TabDraw
        this.setLayout(new BorderLayout());

        // 2. Instancier l'objet (sinon zoneEcriture est null)
        this.classDraw = new DrawArea();
        this.classTool = new ToolBar(classDraw);
        
        // 3. Ajouter l'instance au panneau
        this.add(this.classDraw, BorderLayout.CENTER);
        this.add(this.classTool, BorderLayout.NORTH);
        
    }
}