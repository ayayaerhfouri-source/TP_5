package TP5;
import java.util.regex.Pattern;
public class Partie2_EX_4 {
    public void inscrire(String email, int age) throws EmailInvalideException, AgeInvalideException {
        if (!isEmailValide(email)) {
            throw new EmailInvalideException("L'email est invalide : " + email);
        }
        if (age < 18) {
            throw new AgeInvalideException("L'âge doit être supérieur ou égal à 18. Âge fourni : " + age);
        }

        System.out.println("Inscription réussie pour l'email : " + email + " et l'âge : " + age);
    }
    private boolean isEmailValide(String email) {
        String regex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return Pattern.matches(regex, email);}
    public static void main(String[] args) {
        Partie2_EX_4 inscription = new Partie2_EX_4();
        try {
            inscription.inscrire("exemple@domaine.com", 25);
        } catch (EmailInvalideException | AgeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
  try {
            inscription.inscrire("exemple@domaine", 25);  // 
        } catch (EmailInvalideException | AgeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            inscription.inscrire("exemple@domaine.com", 16);
        } catch (EmailInvalideException | AgeInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
