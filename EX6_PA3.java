package TP5;

public class EX6_PA3 {

    public static <T> void afficherTableau(T[] tableau) {
        for (T element : tableau) {
            System.out.println(element);
        }
    }
    public static <T> T getPremier(T[] tableau) {
        if (tableau != null && tableau.length > 0) {
            return tableau[0];
        } else {
            throw new IllegalArgumentException("Le tableau est vide.");
        }
    }
    public static void main(String[] args) {

        Integer[] tableauInteger = {1, 2, 3, 4, 5};
        System.out.println(" tableau d'Integer:");
        afficherTableau(tableauInteger);
        System.out.println(" tableau d'Integer : " + getPremier(tableauInteger));

        String[] tableauString = {"aya", "ali", "fati"};
        System.out.println("\n tableau de String:");
        afficherTableau(tableauString);
        System.out.println("Premier élément du tableau de String : " + getPremier(tableauString));
    }
}