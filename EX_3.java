package TP5;
import java.util.Scanner;

public class EX_3 {
	public static void tab_if() {
		int[] tab= {1,2,4,6,9};
		Scanner sc=new Scanner(System.in);
		System.out.println("entre l'index ");
		int i=sc.nextInt();
		if(i>=0 && i<tab.length) {
			System.out.println("l'element a l'index"+ i+"est"+tab[i]);
		}else {
            System.out.println("Erreur : L'index est hors des limites du tableau.");
        }
	
	}
	public static void avec_try() {
		int[] tab = {1, 2, 3, 4, 5};  
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Entrez un index entre 0 et 4 :");
        int i = sc.nextInt();
        try {
        	System.out.println("l'element a l'index"+ i+"est"+tab[i]);
       }
        catch(ArrayIndexOutOfBoundsException  e) {
        	 System.out.println("Erreur : L'index est hors des limites du tableau.");
        	
        }
	}
	public static void main(String[] args) {
        tab_if();
        avec_try();
    }

}
