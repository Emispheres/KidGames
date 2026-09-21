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
//        var p = DaoFactory.quizz().read(7);
//        System.out.println("p = " + p);
//        p.setLevel(7);
//        p.setQuestion("Qui est le plus grand saboteur ?");
//        p.setAnswer("Florian");
//        DaoFactory.quizz().save(p);
//        System.out.println("p = " + DaoFactory.quizz().read(1));

        Quizz qnew = new Quizz();
        qnew.setLevel(2);
        qnew.setQuestion("Quelle est la capitale de la France ?");
        qnew.setAnswer("Paris");
        DaoFactory.quizz().save(qnew);
        for (Quizz quizz : DaoFactory.quizz().list()) {
            System.out.println("Question / Réponse = " + quizz);
        }

        DbConnection.closeConnection();
    }
}
