/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hashedPwd;

import java.util.Arrays;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTabbedPane;

/**
 *
 * @author Florian Manse
 */
public class AdminLoginPopup {
    
    /**
     * Show a dialog popup to ask the user's password
     * @param parentComponent the component to center the popup on
     * @return true if correct password, else false
     * @author Florian Manse
     */
    public static boolean askAdminPassword(JTabbedPane parentComponent) {
        JPasswordField pwdField = new JPasswordField();

        int result = JOptionPane.showConfirmDialog(
                parentComponent,
                pwdField,
                "Mot de passe Admin",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return false; // cancelled by the user
        }

        char[] pwdUser = pwdField.getPassword();

        try {
            String token = AdminAuthentication.getAdminToken();
            PasswordAuthentication pa = new PasswordAuthentication();
            boolean ok = pa.authenticate(pwdUser, token);
            return ok;
        } catch (AdminAuthenticationException ex) {
            JOptionPane.showMessageDialog(null, "Erreur de lecture du mot de passe admin.");
            return false;
        } finally {
            Arrays.fill(pwdUser, '0'); // erase password from memory
        }
    }
}
