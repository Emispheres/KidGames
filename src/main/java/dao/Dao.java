package dao;

import dbConnection.DbConnection;
import dbConnection.DbConnectionException;
import entities.Identifiable;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

/**
 *
 * @author Rémi V
 * @param <T>
 */
public abstract class Dao<T extends Identifiable> {
    
    /**
     * Name of the table
     */
    protected String table;
    /**
     * name of the field content id
     */
    protected String idField;

    public Dao(String table, String idField) {
        this.table = table;
        this.idField = idField;
    }

    protected abstract T createEntity(ResultSet rs) throws DbConnectionException;

    protected abstract PreparedStatement createInsertStatement(T entity) throws DbConnectionException;

    protected abstract PreparedStatement createUpdateStatement(T entity) throws DbConnectionException;

    /**
     * add in table
     *
     * @param entity
     */
    public void create(T entity) throws DbConnectionException {
        try {
            var stmt = createInsertStatement(entity);
            stmt.executeUpdate();
            var keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                int key = keys.getInt(1);
                entity.setId(key);
            }
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
    }

    /**
     * read entity from id
     *
     * @param id L'identifiant de l'entité à récupérer.
     * @return
     */
    public T read(int id) throws DbConnectionException {
        T entity = null;
        String sql = "SELECT * FROM " + table + " WHERE " + idField + "=?";
        try (PreparedStatement stmt = DbConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            var rs = stmt.executeQuery();
            if (rs.next()) {
                entity = createEntity(rs);
            }
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
        return entity;
    }

    /**
     * Update entity
     *
     * @param entity
     */
    public void update(T entity) throws DbConnectionException {
        try {
            var stmt = createUpdateStatement(entity);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
    }

    /**
     * Delete entity
     *
     * @param entity
     */
    public void delete(T entity) throws DbConnectionException {
        delete(entity.getId());
    }

    /**
     * Delete entity when you know the ID
     *
     * @param id
     */
    public void delete(int id) throws DbConnectionException {
        String sql = "DELETE FROM " + table + " WHERE " + idField + "=?";
        try (PreparedStatement stmt = DbConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
    }


    /**
     * 
     *
     *
     * @return Collection d'entités.
     */
    public Collection<T> list() throws DbConnectionException {
        Collection<T> list = new ArrayList<>();
        String sql = "SELECT * FROM " + table;
        try (PreparedStatement stmt = DbConnection.getConnection().prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(createEntity(rs));
            }
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
        return list;
    }
    
    public Collection<T> listQuizzByLevel(int level) throws DbConnectionException{
        Collection<T> list = new ArrayList<>();
        String sql = "SELECT * FROM " + table + " WHERE level=" + level;
        try (PreparedStatement stmt = DbConnection.getConnection().prepareStatement(sql)){
            var rs = stmt.executeQuery();
            while(rs.next()){
                list.add(createEntity(rs));
            }
        }catch (SQLException ex){
            throw new DbConnectionException(ex);
        }
        return list;
    }

    /**
     * Save the table with the entity add or update
     *
     * @param entity Entité contenant les données à injecter dans la table.
     */
    public void save(T entity) {
        if (entity.getId() == null) {
            create(entity);
        } else {
            update(entity);
        }
    }
}
