package TP5;
import java.util.Scanner;

public class EX_8 {

   
    public static void age(int age) throws IllegalArgumentException {
        if(age < 18) {
            throw new IllegalArgumentException("L'âge doit être supérieur ou égal à 18.");
        } else {
            System.out.println("L'âge est : " + age);
        }
    }

    public static void main(String[] args) {
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.println("Entrez l'âge :");
        a = sc.nextInt();  

        try {
          
            age(a);
        } catch (IllegalArgumentException e) {
            
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}