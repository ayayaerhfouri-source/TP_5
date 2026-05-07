package TP5;
import java.util.Scanner;

public class EX_2 {
	public static void chaine_sans_trycatch(String ch) {
		if(ch==null) {System.out.println("la chaine est null");
	}
		else {
			System.out.println("la langaur de chaine ="+ch.length());
		}
}
	public static void avec_try_catch(String ch) {
		try {
			System.out.println("le langeur de chaine egale:"+ch.length());
	
		}
		catch(NullPointerException e) {
			System.out.println("la langeur est null");
		}
	}
	public static void main(String[] args) {
		String ch;
		Scanner sc =new Scanner(System.in);
		System.out.println("entre la chaine ");
		ch=sc.nextLine();
		//la methode sans try catch
		chaine_sans_trycatch(ch);
		//la methode avec  try catch
		avec_try_catch( ch);
	}
	}
