package TP5;
public class Voiture<T> extends Vehicule<T> {
    public Voiture(T vitesse) {
        super(vitesse);  
    }
    public void klaxonner() {
        System.out.println("La voiture klaxonne !");
    }
}