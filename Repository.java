package TP5;

public class Repository<T> {
    public void save(T obj) {
        System.out.println("Objet de type " + obj.getClass().getSimpleName() + " sauvegardé : " + obj);
    }
}