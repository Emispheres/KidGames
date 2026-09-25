/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui.Quizz;

import dao.Dao;
import dao.DaoQuizz;
import entities.Quizz;
import java.awt.*;
import java.awt.event.*;
import java.text.Collator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.Random;
import java.util.List;
import javax.swing.*;

/**
 *
 * @author Emile Dzawa
 */
public class QuestionArea extends JPanel {

    
    // The question on screen
    public JLabel questionOnScreen;
    // Response Input
    public JTextField responseInput;
    // The valid response
    public String response;
    // The zone where to display the message after verification
    private JPanel msgPanel;

    // Database Quizz Table
    DaoQuizz daoQ = new DaoQuizz();
    
    // Array of questions from the database
    List<Quizz> list;
    
    public QuestionArea(int difficulty) {
        
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(200, 100));
        this.setLayout(new BorderLayout());
        
        // Fetch the list of questions filtered by difficulty level
        list = new ArrayList<>(daoQ.listQuizzByLevel(difficulty));
        
        
        // Get a random quizz question
        Quizz currentQuizz = list.get(new Random().nextInt(list.size()));
        
        questionOnScreen = new JLabel(currentQuizz.getQuestion());
        questionOnScreen.setFont(new Font("Monospaced", Font.BOLD, 20));

        responseInput = new JTextField("Votre réponse");
        
        currentQuizz.getQuestion();
        response = currentQuizz.getAnswer();
        msgPanel = new JPanel();
        
        this.add(questionOnScreen, BorderLayout.NORTH);
        this.add(responseInput, BorderLayout.SOUTH);
        this.add(msgPanel, BorderLayout.CENTER);
    }
    
    public static String Normalize(String texte) {
        if (texte == null) return "";

        // 1. Passage en minuscules
        String minuscules = texte.toLowerCase();

        // 2. Séparation des lettres et des accents
        String normalise = Normalizer.normalize(minuscules, Normalizer.Form.NFD);

        // 3. Suppression des accents
        return normalise.replaceAll("\\p{InCombiningDiacriticalMarks}+", "").trim();
    }
    
    public void CheckResponse(){
        try {
        // Verification message (False / True)
        JLabel msg = new JLabel();
        msg.setHorizontalAlignment(JLabel.CENTER);
        
        // Get user answer
        String userAnswer = responseInput.getText();
        //response.char
        if (Normalize(response).equals(Normalize(userAnswer))) {
            
            // Creating a custom message depending on the user's answer
            msg.setHorizontalAlignment(JLabel.CENTER);
                msg.setText("Bonne réponse : " + this.response + ". Bravo !");
                msg.setForeground(Color.GREEN);
                msg.setFont(new Font("Monospaced", Font.BOLD, 20));
            
        } else {
                System.out.println(response);
                msg.setText("Mauvaise réponse, réessayez.");
                msg.setForeground(Color.RED);
                msg.setFont(new Font("Monospaced", Font.PLAIN, 20));
            }
        
        this.remove(msgPanel);
        msgPanel = new JPanel();
        msgPanel.add(msg);
        this.add(msgPanel, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
         
         } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Veuillez saisir un nombre valide");
        }
    }
    
    public void eventSoluce() {
        JOptionPane.showMessageDialog(this, "La réponse est : " + this.response);
    }
    
    
}