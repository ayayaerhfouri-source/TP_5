package TP5;

public class EX7_p3 {
    public static <T extends Number> double somme(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }
    public static void main(String[] args) {
        Integer a1 = 5;
        Integer b1 = 10;
        System.out.println("Somme de Integer : " + somme(a1, b1));
        Double a2 = 5.5;
        Double b2 = 10.2;
        System.out.println("Somme de Double : " + somme(a2, b2));
        Float a3 = 5.5f;
        Float b3 = 10.5f;
        System.out.println("Somme de Float : " + somme(a3, b3));
    }
}
