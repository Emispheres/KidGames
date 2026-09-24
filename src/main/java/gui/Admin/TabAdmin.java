package gui.Admin;

import containers.LabelAndField;
import dao.Dao;
import dao.DaoFactory;
import dao.DaoQuizz;
import dbConnection.DbConnection;
import dbConnection.DbConnectionException;
import entities.Quizz;
import java.awt.FlowLayout;
import java.util.Collection;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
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
        private JLabel QALabel;
        private Dao bddQuizz;
        private LabelAndField questionPanel, answerPanel;
        private JRadioButton jrb1, jrb2;

        public TabAdmin() {

            initGui();
        }

        private void refreshCombo() {
            questionBox.removeAllItems();
            Collection<Quizz> list = bddQuizz.list();
            for (Quizz q : list) {
                questionBox.addItem(q);
            }
            if (questionBox.getItemCount() > 0) {
                questionBox.setSelectedIndex(0);
            }

            questionBox.revalidate();
            questionBox.repaint();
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
        // Les labels des boutons radio
        new ButtonGroup();
        jrb1 = new JRadioButton("Facile");
        jrb2 = new JRadioButton("Difficile");
        ButtonGroup bg = new ButtonGroup();
        bg.add(jrb1);
        bg.add(jrb2);
        this.add(jrb1);
        this.add(jrb2);
        jrb1.setSelected(true);

        // Gestion du champ des questions
        questionPanel = new LabelAndField("Question : ", 50, "Entrez votre question");
        // Gestion du champ de la réponse
        answerPanel = new LabelAndField("Réponse : ", 50, "Entrez votre réponse");

        // Affichage de la question selectionnée dans les champs admin
        questionBox.addActionListener((e) -> {
            Quizz quizz = (Quizz) questionBox.getSelectedItem();
            if (quizz == null) {
                return;
            }

            questionPanel.setText(quizz.getQuestion());
            answerPanel.setText(quizz.getAnswer());

            if (quizz.getLevel() == 1) {
                jrb1.setSelected(true);
            } else {
                jrb2.setSelected(true);
            }
            repaint();
            revalidate();
        });

        buttonPanel = new JPanel();
        // Creation of the buttons to add a quiiz
        AdminButton addButton = new AdminButton("Ajouter", bddQuizz);
        addButton.addActionListener(e -> {
            String addQuestion = questionPanel.getText();
            String addAnswer = answerPanel.getText();
            Quizz qnew = new Quizz();
            int level = jrb1.isSelected() ? 1 : 2;
            System.out.println(addQuestion);
            System.out.println(addAnswer);
            qnew.setLevel(level);
            qnew.setQuestion(addQuestion);
            qnew.setAnswer(addAnswer);

            DaoFactory.quizz().save(qnew);

            System.out.println("Ajout OK, ID généré : " + qnew.getId());
            JOptionPane.showMessageDialog(
                    null,
                    "Votre quizz a bien été ajouté", 
                    "Confirmation", 
                    JOptionPane.INFORMATION_MESSAGE);
            refreshCombo();
            repaint();
            this.revalidate();
        });
        
        //Creation of button to delete a quizz
        AdminButton deleteButton = new AdminButton("Supprimer", bddQuizz);

        deleteButton.addActionListener(e -> {
                int result = JOptionPane.showConfirmDialog(
                null,
                "Êtes vous sur de vouloir supprimer ? ",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            Quizz qDelete = (Quizz) questionBox.getSelectedItem();
            if (qDelete != null) {
                int id = qDelete.getId();
                bddQuizz.delete(id); // suppression dans la base
                JOptionPane.showMessageDialog(null, 
                        "Vous avez bien supprimé ce quizz", 
                        "Validation", 
                        JOptionPane.INFORMATION_MESSAGE);

                // rafraîchir le combo
                refreshCombo();
            }           
        } else {
            JOptionPane.showMessageDialog(null,
                    "Annulation confirmée, le quizz n'est pas supprimé.", 
                    "Annulation", 
                    JOptionPane.ERROR_MESSAGE);
        }

        });

        //Creation of button to update a quizz
        AdminButton updateButton = new AdminButton("Modifier", bddQuizz);
        updateButton.addActionListener(e -> {
            Quizz qUpdate = (Quizz) questionBox.getSelectedItem();
            int id = qUpdate.getId();

            String addQuestion = questionPanel.getText();
            String addAnswer = answerPanel.getText();
            qUpdate.setId(id);
            int level = jrb1.isSelected() ? 1 : 2;
            qUpdate.setLevel(level);
            qUpdate.setQuestion(addQuestion);
            qUpdate.setAnswer(addAnswer);

            DaoFactory.quizz().save(qUpdate);
            
            JOptionPane.showMessageDialog(
                    null,
                    "Votre quizz a bien été modifié", 
                    "Confirmation", 
                    JOptionPane.INFORMATION_MESSAGE);
            repaint();
            this.revalidate();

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
