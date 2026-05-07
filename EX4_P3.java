package TP5;

public class EX3_P3 {
    public interface Calcul<T> {
        T addition(T a, T b);
    }
    public static class CalculInteger implements Calcul<Integer> {
        @Override
        public Integer addition(Integer a, Integer b) {
            return a + b;
        }
    }
    public static class CalculDouble implements Calcul<Double> {
        @Override
        public Double addition(Double a, Double b) {
            return a + b;
        }
    }

    public static void main(String[] args) {
        Calcul<Integer> calculInteger = new CalculInteger();
        Integer resultatInteger = calculInteger.addition(5, 10);
        System.out.println("Addition de Integer : " + resultatInteger);

        Calcul<Double> calculDouble = new CalculDouble();
        Double resultatDouble = calculDouble.addition(5.5, 10.2);
        System.out.println("Addition de Double : " + resultatDouble);
    }
}
