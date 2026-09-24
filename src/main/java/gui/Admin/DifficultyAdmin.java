package gui.Admin;

import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

/**
 *
 * @author Rémi V
 */
public class DifficultyAdmin extends JPanel{
    private JRadioButton jrb1;
    private JRadioButton jrb2;
    
    public DifficultyAdmin(){
        jrb1 = new JRadioButton("Facile");
        jrb2 = new JRadioButton("Difficile");
        ButtonGroup bg = new ButtonGroup();
        bg.add(jrb1);
        bg.add(jrb2);
        this.add(jrb1);
        this.add(jrb2);
        jrb1.setSelected(true);
    }
    
    public JRadioButton getEasyBtn(){
        return jrb1;
    }
    
    public JRadioButton getHardBtn(){
        return jrb2;
    }
}
