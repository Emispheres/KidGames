/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hashedPwd;

/**
 *
 * @author Herbert 
 */
public class MainClass {

    public static void main(String[] args) {
        // Un scanner pour interagir avec l'utilisateur
        java.util.Scanner sc = new java.util.Scanner(System.in);
        // Un outil de hashage
        PasswordAuthentication pa = new PasswordAuthentication();
        // Les variables à utiliser
        String passwordToHash, // Le mot de passe initial
                hashedPassword, // Le mot de passe hashé à stocker en DB
                passwordToCheck; // Le mot de passe à comparer
        // Un booléen pour recevoir le résultat de la comparaison
        boolean isOk;

        // Saisie du mot de passe initial
        System.out.print("Entrez le mot de passe à hasher : ");
        passwordToHash = sc.nextLine();
        // Hashage du mot de passe
        // Constatez le temps qu'il lui faut, et encore le coût par défaut est
        // de 16, essayez de le monter à 20 vous verrez la différence !
        // Plus c'est long, plus un hacker aura de mal à hacker puisqu'il perd
        // beaucoup de temps. D'un autre côté, ça rend le programme moins 
        // réactif. Un coût de 16 est un bon compromis.
        hashedPassword = pa.hash(passwordToHash.toCharArray());
        // Montrer la valeur à stocker dans la DB
        System.out.println("Mot de passe hashé = " + hashedPassword);

        // Saisie du mot de passe à comparer
        System.out.print("Entrez le mot de passe à vérifier : ");
        passwordToCheck = sc.nextLine();

        // Comparaison des mots de passe
        isOk = pa.authenticate(passwordToCheck.toCharArray(), hashedPassword);

        // Affichage du résultat
        if (isOk) {
            System.out.println("C'est le bon mot de passe");
        } else {
            System.out.println("Mauvais mot de passe");
        }
    }

}

