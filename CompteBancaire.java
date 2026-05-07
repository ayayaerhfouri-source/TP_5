package TP5;
public class MontantInvalideException extends Exception {
    public MontantInvalideException(String message) {
        super(message);}}
public class SoldeInsuffisantException extends Exception {
    public SoldeInsuffisantException(String message) {
        super(message);}}
public class CompteBancaire { 
    private double solde;
    public CompteBancaire(double soldeInitial) {
        this.solde = soldeInitial;}
    public void verser(double montant) throws MontantInvalideException {
        if (montant <= 0) {
            throw new MontantInvalideException("Le montant doit être supérieur à zéro.");}
        solde += montant;
        System.out.println("Montant versé : " + montant + ", Nouveau solde : " + solde);}
    public void retirer(double montant) throws SoldeInsuffisantException, MontantInvalideException {
        if (montant <= 0) {
            throw new MontantInvalideException("Le montant doit être supérieur à zéro."); }
        if (montant > solde) {
            throw new SoldeInsuffisantException("Solde insuffisant pour retirer " + montant); }
        solde -= montant;
        System.out.println("Montant retiré : " + montant + ", Nouveau solde : " + solde);}
    public void afficherSolde() {
        System.out.println("Solde actuel : " + solde);}
    public static void main(String[] args) {
        CompteBancaire compte = new CompteBancaire(1000);
        try {
            compte.verser(500);
            compte.afficherSolde();
        } catch (MontantInvalideException e) {
            System.out.println("Erreur de versement : " + e.getMessage());
        }
        try {
            compte.retirer(1500);  
            compte.afficherSolde();
        } catch (SoldeInsuffisantException | MontantInvalideException e)
            System.out.println("Erreur de retrait : " + e.getMessage());
        } 
        try {
            compte.retirer(0);  
            compte.afficherSolde();
        } catch (SoldeInsuffisantException | MontantInvalideException e) {
            System.out.println("Erreur de retrait : " + e.getMessage());
        }
    }
}