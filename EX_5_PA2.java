package TP5;

public class EX_5_PA2 {

    public void login(String username, String password) throws AuthentificationException {
        String validUsername = "admin";
        String validPassword = "password123";

        if (!username.equals(validUsername) || !password.equals(validPassword)) {
            throw new AuthentificationException("Identifiants incorrects");
        }

        System.out.println("Authentification réussie !");
    }

    public static void main(String[] args) {
    	EX_5_PA2 app = new EX_5_PA2();

        try {
            app.login("user", "wrongpassword");
        } catch (AuthentificationException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            app.login("admin", "password123");
        } catch (AuthentificationException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
