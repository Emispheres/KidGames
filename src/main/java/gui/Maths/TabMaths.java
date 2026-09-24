/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Maths;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

/**
 * Class representing the Maths game.
 * @author Florian Manse
 */
public class TabMaths extends JPanel {
    // Attributes
    DifficultyChoice difficultyBtns;
    OperationPanel operationZone;
    JPanel opeAndRes;
    InputPanel inputZone;
    ButtonsPanel btnZone;
    int difficulty = 1;

    // Methods
    public TabMaths() {
        setTabMaths();
    }

    /**
     * Method used to build the whole TabMaths.
     * @author Florian Manse
     */
    private void setTabMaths() {
        // Layout of the panel
        this.setLayout(new BorderLayout());
        
        // Adding difficulty buttons north of the panel
        setDifficultyButtons();
        this.add(difficultyBtns, BorderLayout.NORTH);
        
        // Adding the generated operation
        opeAndRes = new JPanel();
        opeAndRes.setLayout(new BoxLayout(opeAndRes, BoxLayout.Y_AXIS));
        operationZone = new OperationPanel(difficulty);
        opeAndRes.add(operationZone);
        
        // Adding the zone to allow user to answer the question
        inputZone = new InputPanel();
        inputZone.getInputArea().addActionListener(e -> eventVerify());
        
        opeAndRes.add(inputZone);
        opeAndRes.setBackground(Color.WHITE);
        this.add(opeAndRes, BorderLayout.CENTER);
        
        // Adding the buttons to allow user interaction
        setButtonZone();
    }

    /**
     * Method to set the necessary events on the Difficulty buttons.
     * @author Florian Manse
     */
    private void setDifficultyButtons() {
        difficultyBtns = new DifficultyChoice();
        difficultyBtns.getEasyBtn().addActionListener(e -> eventRefresh());
        difficultyBtns.getHardBtn().addActionListener(e -> eventRefresh());
        add(difficultyBtns, BorderLayout.NORTH);
    }

    /**
     * Method to set the necessary events on the interaction buttons.
     * @author Florian Manse
     */
    private void setButtonZone() {
        btnZone = new ButtonsPanel();
        btnZone.getVerifyButton().addActionListener(e -> eventVerify());
        btnZone.getSoluceButton().addActionListener(e -> eventSoluce());
        btnZone.getRefreshButton().addActionListener(e -> eventRefresh());
        this.add(btnZone, BorderLayout.SOUTH);
    }

    /**
     * Method that will be used for the button verify, allow to compare the user's
     * answer with the expected result, if it is correct it shows a congratulation 
     * message, else a try again message.
     * @author Florian Manse
     */
    private void eventVerify() {
        try {
            // Reading the user answer
            int reponse = inputZone.getAnswer();
            boolean correct = (operationZone.getResult() == reponse);
            
            // Removing the opeAndRes panel and reforming it
            this.remove(opeAndRes);
            opeAndRes = new JPanel();
            opeAndRes.setLayout(new BoxLayout(opeAndRes, BoxLayout.Y_AXIS));
            opeAndRes.add(operationZone);
            
            // Creating a custom message depending on the user's answer
            JLabel msg = new JLabel();
            msg.setHorizontalAlignment(JLabel.CENTER);
            if (correct) {
                msg.setText("Bonne réponse : " + operationZone.getResult() + ". Bravo !");
                msg.setForeground(Color.GREEN);
                msg.setFont(new Font("Monospaced", Font.BOLD, 30));
            } else {
                msg.setText("Mauvaise réponse, réessayez.");
                msg.setForeground(Color.RED);
                msg.setFont(new Font("Monospaced", Font.PLAIN, 30));
            }

            opeAndRes.add(msg);
            // We don't forget about the inputZone
            opeAndRes.add(inputZone);
            // Adding back the opeAndRes panel to the TabMaths
            this.add(opeAndRes, BorderLayout.CENTER);
            this.revalidate();
            this.repaint();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Veuillez saisir un nombre valide");
        }
    }

    /**
     * Method that will be used for the soluce button, allow to show a popup to
     * give away the answer to the user when asked for it.
     * @author Florian Manse
     */
    private void eventSoluce() {
        JOptionPane.showMessageDialog(this, "La réponse est : " + String.valueOf(operationZone.getResult()));
    }

    /**
     * Method that will be used in the refresh button and the difficulty buttons,
     * allow to generate a new calculation to display taking into consideration 
     * the difficulty choice.
     * @author Florian Manse
     */
    private void eventRefresh() {
        JRadioButton jrbEasy = difficultyBtns.getEasyBtn();
        JRadioButton jrbHard = difficultyBtns.getHardBtn();
        // Case where the user selected the easy difficulty
        if (jrbEasy.isSelected()) {
            this.difficulty = 1;
            this.remove(opeAndRes);
            opeAndRes = new JPanel();
            opeAndRes.setLayout(new BoxLayout(opeAndRes, BoxLayout.Y_AXIS));
            operationZone = new OperationPanel(difficulty);
            opeAndRes.add(operationZone);
            opeAndRes.add(inputZone);
            this.add(opeAndRes, BorderLayout.CENTER);
            opeAndRes.repaint();
            opeAndRes.revalidate();
        }
        // Case where the user selected the hard difficulty
        if (jrbHard.isSelected()) {
            this.difficulty = 2;
            this.remove(opeAndRes);
            opeAndRes = new JPanel();
            opeAndRes.setLayout(new BoxLayout(opeAndRes, BoxLayout.Y_AXIS));
            operationZone = new OperationPanel(difficulty);
            opeAndRes.add(operationZone);
            opeAndRes.add(inputZone);
            this.add(opeAndRes, BorderLayout.CENTER);
            opeAndRes.repaint();
            opeAndRes.revalidate();
        }
    }

    public int getDifficulty() {
        return difficulty;
    }

}
