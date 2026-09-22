package main;

import dao.DaoFactory;
import dbConnection.DbConnection;
import entities.Quizz;

/**
 *
 * @author Rémi V
 */
public class mainTest {

    public static void main(String[] args) {

        for (Quizz quizz : DaoFactory.quizz().list()) {
            System.out.println("Question / Réponse = " + quizz);
        }
//        var p = DaoFactory.quizz().read(1);
//        System.out.println("p = " + p);
//        p.setLevel(1);
//        p.setQuestion("Creer une question");
//        p.setAnswer("");
//        DaoFactory.quizz().save(p);
//        System.out.println("p = " + DaoFactory.quizz().read(1));

        Quizz qnew = new Quizz();
        qnew.setLevel(1);
        qnew.setQuestion("Quel est le contraire de “grand” ? ");
        qnew.setAnswer("Petit");
        DaoFactory.quizz().save(qnew);
        for (Quizz quizz : DaoFactory.quizz().list()) {
            System.out.println("Question / Réponse = " + quizz);
        }

        DbConnection.closeConnection();
    }
}
