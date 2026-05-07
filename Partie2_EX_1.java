public class Partie2_EX_1 {
    private double solde;
    public Partie2_EX_1(double soldeInitial) {
        this.solde = soldeInitial;}
    public void verser(double montant) {
        solde += montant;
        System.out.println("Montant versé : " + montant + ", Nouveau solde : " + solde); }
    public void retirer(double montant) throws SoldeInsuffisantException {
        if (montant > solde) {
           throw new SoldeInsuffisantException("Solde insuffisant. Impossible de retirer " + montant);
        }
        solde -= montant;
        System.out.println("Montant retiré : " + montant + ", Nouveau solde : " + solde);
    }
    public void afficherSolde() {
        System.out.println("Solde actuel : " + solde);
    } public static void main(String[] args) {
        Partie2_EX_1 compte = new Partie2_EX_1(1000);
        try {
            compte.retirer(500);  
            compte.afficherSolde();
        } catch (SoldeInsuffisantException e) {
           
            System.out.println("Erreur : " + e.getMessage()); }
        try {
            compte.retirer(600);  
            compte.afficherSolde();
        } catch (SoldeInsuffisantException e) {
          
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}