package TP5;
import java.util.Scanner;
public class E1 {
    
    public static double calcule(int a, int b) throws ArithmeticException {
 
        if (b == 0) {
            throw new ArithmeticException("Division impossible par 0");
        }
        double x= a / b; 
        return  x;
    }    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;
        double resultat;  
        
        try {
            System.out.println("Entrez le premier nombre : ");
            a = sc.nextInt();
            System.out.println("Entrez le deuxième nombre  : ");
            b = sc.nextInt();
            resultat = calcule(a, b);  
            System.out.println("Résultat = " + resultat);
            
        } catch (ArithmeticException e) {
            System.out.println("Division impossible par 0");
            
        } catch (InputMismatchException e) { 
            System.out.println(" entrer des nombres entiers");
        }
      
    }
}