package dao;

/**
 *
 * @author Rémi V
 */
public final class DaoFactory {

    private static DaoQuizz quizz;

    
    private DaoFactory(){}

    public static DaoQuizz quizz() {
        if (quizz == null) {
            quizz = new DaoQuizz();
        }
        return quizz;
    }
    
}
