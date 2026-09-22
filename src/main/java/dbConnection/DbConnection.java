package dbConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author Herbert Caffarel
 */
public final class DbConnection {

    private static Connection connection;

    private DbConnection() {
    }

    public static Connection getConnection() throws DbConnectionException {
        if (connection == null) { // on génère la connexion si ça n'a jamais été fait (mode lazy)
            try {
                Properties props = new Properties();
                // Récupérer un fichier de configuration inclus dans l'arborescence du projet
                // Par défaut maven regarde dans src/java/resources
                // Pour pouvoir y accéder après compilation et création du jar, 
                // il faut utiliser cette ligne de commande bien compliquée
                var instream = DbConnection.class.getClassLoader().getResourceAsStream("db.properties");
                props.load(instream);
                Class.forName("org.mariadb.jdbc.Driver");
                String url = props.getProperty("url") + props.getProperty("dbname");
                connection = DriverManager.getConnection(url, props);
            } catch (ClassNotFoundException | SQLException | IOException ex) {
                throw new DbConnectionException(ex);
            }
        }
        return connection;
    }

    public static void closeConnection() throws DbConnectionException {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ex) {
                throw new DbConnectionException(ex);
            }
            connection = null;
        }
    }

}
