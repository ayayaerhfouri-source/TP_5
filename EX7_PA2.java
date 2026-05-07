package TP5;

public class  EX7_PA2{

    private static final double LIMITE_QUOTA = 1000.0; 
    public void telechargerFichier(double taille) throws QuotaDepasseException {
        if (taille > LIMITE_QUOTA) {
            throw new QuotaDepasseException("Quota dépassé. Taille du fichier : " + taille + " Mo, limite : " + LIMITE_QUOTA + " Mo.");
        }
        System.out.println("Téléchargement du fichier de " + taille + " Mo en cours...");
    }
    public static void main(String[] args) {
    	 EX7_PA2 gestionFichiers = new  EX7_PA2();

        try {
            gestionFichiers.telechargerFichier(500.0);  
        } catch (QuotaDepasseException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            gestionFichiers.telechargerFichier(1200.0);  
        } catch (QuotaDepasseException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}