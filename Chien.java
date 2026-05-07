package TP5;

public class Chien extends Animal<String> {

    public Chien(String nom) {
        super(nom);  
    }

    public void aboyer() {
        System.out.println(nom + " hhn");
    }
}
