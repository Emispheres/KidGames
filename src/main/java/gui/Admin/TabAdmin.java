package gui.Admin;

import containers.LabelAndField;
import dao.Dao;
import dao.DaoFactory;
import dao.DaoQuizz;
import dbConnection.DbConnection;
import dbConnection.DbConnectionException;
import entities.Quizz;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTabbedPane;

/**
 *
 * @author Rémi V
 */
public class TabAdmin extends JPanel {
    private String Q, A;
    private JPanel levelList, QAPanel, buttonPanel;
    private JComboBox questionBox;
    private ButtonGroup levelGroup;
    private JLabel QALabel;
    private Dao bddQuizz;
    private LabelAndField questionPanel, answerPanel;

    public TabAdmin() {

        initGui();
    }

    private void refreshCombo() {
        questionBox.removeAllItems();
        Collection<Quizz> list = bddQuizz.list();
        for (Quizz q : list) {
            questionBox.addItem(q);
        }
    }
    

    private void initGui() {
        // Gestion de l'administration : plusieurs champs les uns au-dessus des
        // autres => c'est un BoxLayout vertical de haut en bas

        this.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        // La bordure avec le titre
        this.setBorder(BorderFactory.createTitledBorder("Paramètre"));

        QAPanel = new JPanel();
        QAPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        QALabel = new JLabel();
        QALabel.setText("Choix à modifier"); // Le label des questions à modifier
        QAPanel.add(QALabel); // Ajout au panneau
        // Affichage des questions de la base de données 

        bddQuizz = new DaoQuizz();
        Collection<Quizz> questions = bddQuizz.list();
        questionBox = new JComboBox<>(questions.toArray());

        QAPanel.add(questionBox);

        levelList = new JPanel();
        levelList.setLayout(new FlowLayout(FlowLayout.LEFT));
        Quizz qLevel = new Quizz();
        String[] levels = {"Facile", "Difficile"}; // Les labels des boutons radio
        levelGroup = new ButtonGroup();
        for (String level : levels) {
            JRadioButton jb = new JRadioButton(level);
            levelGroup.add(jb); // Ajout au groupe
            levelList.add(jb); // Ajout au JPanel
            if (level.equals("Facile")) { // On préselectionne Facile
                qLevel.setLevel(1);
                jb.setSelected(true);
                repaint();
                revalidate();
            }
            else if (level.equals("Difficile")){
                qLevel.setLevel(2);
                repaint();
                revalidate();
            }
        }

        // Gestion des questions
        questionPanel = new LabelAndField("Question : ", 50, "Entrez votre question");
        // Gestion de la réponse
        answerPanel = new LabelAndField("Réponse : ", 50, "Entrez votre réponse");

        
        questionBox.addActionListener((e) -> {
            Quizz quizz = (Quizz) questionBox.getSelectedItem();
            Q = quizz.getQuestion();
            A = quizz.getAnswer();
            questionPanel.setText(Q);
            answerPanel.setText(A);
            repaint();
            this.revalidate();});

        buttonPanel = new JPanel();
        // Creation of the buttons to allow user to open new games
        AdminButton addButton = new AdminButton("Ajouter", bddQuizz);
        addButton.addActionListener(e -> {
            String addQuestion = questionPanel.getText();
            String addAnswer = answerPanel.getText();
            Quizz qnew = new Quizz();
            System.out.println(addQuestion);
            System.out.println(addAnswer);
            qnew.setLevel(1);
            qnew.setQuestion(addQuestion);
            qnew.setAnswer(addAnswer);

            DaoFactory.quizz().save(qnew);

            System.out.println("Ajout OK, ID généré : " + qnew.getId());

            refreshCombo();
        });

        AdminButton deleteButton = new AdminButton("Supprimer", bddQuizz);

        deleteButton.addActionListener(e -> {
            Quizz qDelete = (Quizz) questionBox.getSelectedItem();
            if (qDelete != null) {
                int id = qDelete.getId();
                bddQuizz.delete(id); // suppression dans la base

                // rafraîchir le combo
                refreshCombo();
            }
        });

        AdminButton updateButton = new AdminButton("Modifier", bddQuizz);
        updateButton.addActionListener(e -> {
            Quizz qUpdate = (Quizz) questionBox.getSelectedItem();
            int id = qUpdate.getId();

            String addQuestion = questionPanel.getText();
            String addAnswer = answerPanel.getText();
            qUpdate.setId(id);
            qUpdate.setLevel(1);
            qUpdate.setQuestion(addQuestion);
            qUpdate.setAnswer(addAnswer);

            DaoFactory.quizz().save(qUpdate);

        });
        // Creation of the panel where to put the buttons
        JPanel buttonZone = new JPanel();
        buttonZone.setLayout(new FlowLayout());
        buttonZone.add(addButton);
        buttonZone.add(updateButton);
        buttonZone.add(deleteButton);
        // Setting layout and adding every element to a JPanel 
        // Setting layout of the TabHome and adding the JPanel where are the elements

        // Ajout des différents sous-panneaux au panneau Panel
        this.add(QAPanel);

        this.add(levelList);
        this.add(questionPanel);
        this.add(answerPanel);
        this.add(buttonZone);

    }
}
