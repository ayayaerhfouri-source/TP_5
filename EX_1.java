package TP5;
import java.util.Scanner;
import java.util.InputMismatchException;
public class EX_1 {
		
	public static double calcule() {
		double r,a,b;
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("entrer premire nombre:");
			a=sc.nextDouble();
			System.out.println("entrer deuxieme nombre:");
			b=sc.nextDouble();
			if(b==0) {
				throw new ArithmeticException("Diviion par 0 n'est pas autoriséee");
			}
			r=a/b;
			return r;
		}
		catch(ArithmeticException e) {
			System.out.println("Erreur : " + e.getMessage());
		}
		catch(InputMismatchException e) {
			System.out.println("saisie invalide");
		}
		return 0;
	}
	public static void  main(String[] args) {
		double resu=calcule();
		if(resu!=0) {
			System.out.println("le resultat de la dividion ="+resu);
		}
	}

}
