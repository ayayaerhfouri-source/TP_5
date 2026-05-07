package TP5;
public class Machine {
    private String etat;  
    public Machine() {
        this.etat = "OFF";  }
    public void demarrer() {
        if (this.etat.equals("ON")) {
            throw new IllegalStateException("La machine est déjà allumée !");
        } else {
            this.etat = "ON";
            System.out.println("La machine est maintenant allumée.");
        } }
    public void eteindre() {
        if (this.etat.equals("OFF")) {
            
            throw new IllegalStateException("La machine est déjà éteinte !");
        } else {
            
            this.etat = "OFF";
            System.out.println("La machine est maintenant éteinte.");}}
    public void afficherEtat() {
        System.out.println("État actuel de la machine : " + this.etat);}
    public static void main(String[] args) {
        Machine Machine1 = new Machine();
        Machine1.afficherEtat();
       Machine1.demarrer();
        try {
            Machine1.demarrer();  
        } catch (IllegalStateException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        Machine1.eteindre();
        try {
            Machine1.eteindre(); 
        } catch (IllegalStateException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}