package dao;

/**
 *
 * @author Rémi V
 */
public final class DaoFactory {

    private static DaoQA qa;

    
    private DaoFactory(){}

    public static DaoQA qa() {
        if (qa == null) {
            qa = new DaoQA();
        }
        return qa;
    }
    
}
