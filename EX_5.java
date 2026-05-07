package TP5;
public class EX_5 {

    public static double racineCarree(int x) {
        if (x < 0) {
      
            throw new IllegalArgumentException("Impossible de calculer la racine carrée d'un nombre négatif.");
        }
        return Math.sqrt(x);
    }

    public static void main(String[] args) {
        try {
            
            System.out.println("Racine carrée de 25 : " + racineCarree(25));
            
            
            System.out.println("Racine carrée de -4 : " + racineCarree(-4)); 
        } catch (IllegalArgumentException e) {
     
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}