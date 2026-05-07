package TP5;
public class Animal<T> {
    T nom;  
    public Animal(T nom) {
        this.nom = nom;
    }
    public void afficherNom() {
        System.out.println("Nom de l'animal : " + nom);
    }
}