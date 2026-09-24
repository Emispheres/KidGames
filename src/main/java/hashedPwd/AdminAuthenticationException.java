/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hashedPwd;

/**
 * Class to generate more specific Exception regarding the Admin authentication
 * @author Florian Manse
 */
public class AdminAuthenticationException extends Exception {

    public AdminAuthenticationException() {
    }

    public AdminAuthenticationException(Throwable cause) {
        super(cause);
    }

    public AdminAuthenticationException(String message) {
        super(message);
    }
    
    public AdminAuthenticationException(String message, Throwable cause) {
        super(message, cause);
    }

    public AdminAuthenticationException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
