package TP5;


public class EX_7 {

    public static void C() {
        System.out.println("Méthode C : Lancement de l'exception.");
        throw new ArithmeticException("Exception lancée dans la méthode C");
    }


    public static void B() {
        System.out.println("Méthode B : Appel de la méthode C.");
        C();  
    public static void A() {
        try {
            System.out.println("Méthode A : Appel de la méthode B.");
            B();  
        } catch (ArithmeticException e) {
            
            System.out.println("Erreur capturée dans la méthode A : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        A();
    }
}