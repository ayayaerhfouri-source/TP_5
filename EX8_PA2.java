public class EX8_PA2 {

    public void validerFormulaire(String nom, String email) throws ChampException {
        if (nom == null || nom.trim().isEmpty()) {
            throw new ChampException("Le champ 'nom' est obligatoire.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new ChampException("Le champ 'email' est obligatoire.");
        }
        System.out.println("Formulaire validé avec le nom : " + nom + " et l'email : " + email);
    }
    public static void main(String[] args) {
        EX8_PA2 formulaire = new EX8_PA2();
        try {
            formulaire.validerFormulaire("Jean Dupont", "jean.dupont@example.com");
        } catch (ChampeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            formulaire.validerFormulaire("", "jean.dupont@example.com");
        } catch (ChampException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            formulaire.validerFormulaire("Jean Dupont", "");
        } catch (ChampException e) {
            System.out.println("Erreur : " + e.getMessage());}
        try {
            formulaire.validerFormulaire("", "");
        } catch (ChampException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}