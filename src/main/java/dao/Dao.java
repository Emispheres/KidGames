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
     * Nom de la table (relation) utilisée.
     */
    protected String table;
    /**
     * Nom du champ contenant l'identifiant de la table.
     */
    protected String idField;

    public Dao(String table, String idField) {
        this.table = table;
        this.idField = idField;
    }

    /**
     * Méthode hydratant et retournant un objet à partir des données lues depuis
     * la table.
     *
     * @param rs Les données hydratant l'entité
     * @return Une entité construite ou null en cas d'erreur.
     */
    protected abstract T createEntity(ResultSet rs) throws DbConnectionException;

    /**
     * Crée la requête préparée permettant l'insertion dans la table.
     *
     * @param entity
     * @return
     * @throws DbConnectionException
     */
    protected abstract PreparedStatement createInsertStatement(T entity) throws DbConnectionException;

    /**
     * Crée la requête préparée permettant la mise à jour dans la table.
     *
     * @param entity
     * @return
     * @throws DbConnectionException
     */
    protected abstract PreparedStatement createUpdateStatement(T entity) throws DbConnectionException;

    /**
     * Ajoute les données de l'entité dans la table.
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
     * Retourne une entité à partir de son identifiant.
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
     * Mise à jour des données de l'entité dans la table.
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
     * Suppression des données de l'entité dans la table.
     *
     * @param entity
     */
    public void delete(T entity) throws DbConnectionException {
        delete(entity.getId());
    }

    /**
     * Suppression des données de la table connaissant l'identifiant.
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
     * Compte le nombre d'occurrence dans la table.
     *
     * @return Le nombre d'occurrences dans la table.
     */
    public int count() throws DbConnectionException {
        String sql = "SELECT COUNT(*) FROM " + table;
        int count = 0;
        try (PreparedStatement stmt = DbConnection.getConnection().prepareStatement(sql)) {
            var rs = stmt.executeQuery();
            if (rs.next()) {
                count = rs.getInt(1);
            }
        } catch (SQLException ex) {
            throw new DbConnectionException(ex);
        }
        return count;
    }

    /**
     * Fournit toutes les données de la table sous forme de collection
     * d'entités.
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
     * Crée ou met à jour la table avec les données de l'entité.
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
