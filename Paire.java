package TP5;

public class Paire<T, U> {
    private T premier;
    private U second;
    public Paire(T premier, U second) {
        this.premier = premier;
        this.second = second;
    }
    public T getPremier() {
        return premier;
    }
    public U getSecond() {
        return second;
    }
    public void setPremier(T premier) {
        this.premier = premier;
    }

    public void setSecond(U second) {
        this.second = second;
    }
    public void afficherPaire() {
        System.out.println("Premier : " + premier + ", Second : " + second);
    }

    public static void main(String[] args) {
     Paire<String, Integer> paire1 = new Paire<>("Nom", 25);
        paire1.afficherPaire();

        Paire<Double, Boolean> paire2 = new Paire<>(12.5, true);
        paire2.afficherPaire();
    }
}