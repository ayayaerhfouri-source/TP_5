package TP5;
import java.util.Scanner;

public class EX_4 {

    public static void convertirEnEntier() {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Entrez un nombre entier :");
        String input = sc.nextLine();
        
        try {
           
            int nombre = Integer.parseInt(input);
            System.out.println("Le nombre entier est : " + nombre);
        } catch (NumberFormatException e) {
     
            System.out.println("Erreur : La chaîne ne peut pas être convertie en entier.");
        }
    }

    public static void main(String[] args) {
    
        convertirEnEntier();
    }
}