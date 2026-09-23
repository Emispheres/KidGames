/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hashedPwd;

import java.io.IOException;
import java.util.Properties;

/**
 *
 * @author Florian Manse
 */
public class AdminAuthentication {
    public static String getAdminToken() throws AdminAuthenticationException {
        try {
            Properties props = new Properties();
            // Récupérer un fichier de configuration inclus dans l'arborescence du projet
            // Par défaut maven regarde dans src/java/resources
            var instream = AdminAuthentication.class.getClassLoader().getResourceAsStream("admin.properties");
            props.load(instream);
            return props.getProperty("adminPassword");
        } catch (IOException ex) {
            throw new AdminAuthenticationException(ex);
        }
    }
}
