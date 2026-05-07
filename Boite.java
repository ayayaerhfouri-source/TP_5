package TP5;

public class Boite<T> {

    private T contenu;  
    public void setContenu(T contenu) {
        this.contenu = contenu;
    }
    public T getContenu() {
        return contenu;
    }

    public static void main(String[] args) {
        Boite<String> boiteString = new Boite<>();
        boiteString.setContenu(" une boîte de String");
        System.out.println("Contenu de la boite String : " + boiteString.getContenu());

      
        Boite<Integer> boiteInteger = new Boite<>();
        boiteInteger.setContenu(123);
        System.out.println("la boite Integer : " + boiteInteger.getContenu());
    }
}
