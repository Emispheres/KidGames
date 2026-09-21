package dao;

import dbConnection.DbConnection;
import dbConnection.DbConnectionException;
import entities.QA;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Rémi V
 */
public class DaoQA extends Dao<QA> {

    public DaoQA() {
        super("quizz", "id");
    }

    @Override
    protected QA createEntity(ResultSet rs) {
        QA qa;
        try {
            qa = new QA();
            qa.setId(rs.getInt("id"));
            qa.setQuestion(rs.getString("questions"));
            qa.setAnswer(rs.getString("answers"));
            qa.setLevel(rs.getInt("level"));
        } catch (SQLException ex) {
            System.getLogger(DaoQA.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            qa = null;
        }
        return qa;
    }

    @Override
    protected PreparedStatement createInsertStatement(QA entity) throws DbConnectionException {
        String sql = "INSERT INTO " + table
                + " SET level=?, questions=?, answers=?";
        try {
            var stmt = DbConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, entity.getQuestion());
            stmt.setString(2, entity.getAnswer());
            stmt.setInt(3, entity.getLevel());
            return stmt;
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
    }

    @Override
    protected PreparedStatement createUpdateStatement(QA entity) throws DbConnectionException {
        String sql = "UPDATE " + table
                + " SET level=?, questions=?, answers=?"
                + " WHERE " + idField + "=?";
        try {
            var stmt = DbConnection.getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmt.setString(1, entity.getQuestion());
            stmt.setString(2, entity.getAnswer());
            stmt.setInt(3, entity.getId());
            stmt.setInt(4, entity.getLevel());
            return stmt;
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
    }
}
