package TP5;
public class EX6_PA2 {
    private String nom;
    private int stock;
    public  EX6_PA2(String nom, int stockInitial) {
        this.nom = nom;
        this.stock = stockInitial;
   }
    public void retirerDuStock(int quantite) throws StockInsuffisantException {
        if (quantite > stock) {
            throw new StockInsuffisantException("Stock insuffisant pour retirer " + quantite + " produits. Stock disponible : " + stock);
        }
        stock -= quantite;
        System.out.println(quantite + " produit(s) retiré(s). Stock restant : " + stock); }
    public void afficherStock() {
        System.out.println("Stock actuel de " + nom + " : " + stock);
    }
    public static void main(String[] args) {
    	 EX6_PA2 produit = new EX6_PA2("T-shirt", 50);
        try {
            produit.retirerDuStock(20);
            produit.afficherStock();
        } catch (StockInsuffisantException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            produit.retirerDuStock(40);
            produit.afficherStock();
        } catch (StockInsuffisantException e) {
            System.out.println("Erreur : " + e.getMessage());}
    }
}