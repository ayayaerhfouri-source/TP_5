package TP5;

public class Vehicule<T> {
    T vitesse;
    public Vehicule(T vitesse) {
        this.vitesse = vitesse;
    }
    public void afficherVitesse() {
        System.out.println("Vitesse du véhicule : " + vitesse);
    }
}