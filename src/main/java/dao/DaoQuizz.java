package dao;

import dbConnection.DbConnection;
import dbConnection.DbConnectionException;
import entities.Quizz;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Rémi V
 */
public class DaoQuizz extends Dao<Quizz> {

    public DaoQuizz() {
        super("QA", "id");
    }

    
    /**
     * Create entity
     * @param rs
     * @return 
     */
    @Override
    protected Quizz createEntity(ResultSet rs) {
        Quizz quizz;
        try {
            quizz = new Quizz();
            quizz.setId(rs.getInt("id"));
            quizz.setQuestion(rs.getString("questions"));
            quizz.setAnswer(rs.getString("answers"));
            quizz.setLevel(rs.getInt("level"));
        } catch (SQLException ex) {
            System.getLogger(DaoQuizz.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            quizz = null;
        }
        return quizz;
    }
    
    

    @Override
    protected PreparedStatement createInsertStatement(Quizz entity) throws DbConnectionException {
        String sql = "INSERT INTO " + table
                + " SET level=?, questions=?, answers=?";
        try {
            var stmt = DbConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, entity.getLevel());
            stmt.setString(2, entity.getQuestion());
            stmt.setString(3, entity.getAnswer());
            
            return stmt;
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
    }

    @Override
    protected PreparedStatement createUpdateStatement(Quizz entity) throws DbConnectionException {
        String sql = "UPDATE " + table
                + " SET level=?, questions=?, answers=?"
                + " WHERE " + idField + "=?";
        try {
            var stmt = DbConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, entity.getLevel());
            stmt.setString(2, entity.getQuestion());
            stmt.setString(3, entity.getAnswer());
            stmt.setInt(4, entity.getId().intValue());
            return stmt;
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
    }
    

}
