package TP5;

public class MainEx9p3 {
    public static void main(String[] args) {
        Voiture<Integer> voiture1 = new Voiture<>(120); 
        voiture1.afficherVitesse();
        voiture1.klaxonner();
        Voiture<Double> voiture2 = new Voiture<>(130.5); 
        voiture2.afficherVitesse();
        voiture2.klaxonner();
    }
}
