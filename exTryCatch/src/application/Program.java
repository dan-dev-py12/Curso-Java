package application;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {

		try (Scanner sc = new Scanner(System.in)){
			
			
			System.out.printf("Digite o primeiro numero: ");
			int n1 = sc.nextInt();
			System.out.printf("O segundo: ");
			int n2 = sc.nextInt();
			
			int res = n1/n2;
			System.out.printf("%d / %d = %d",n1,n2,res);
			
			
			
			
		}catch (ArithmeticException e ){
			System.out.println("Nao e possivel dividir por zero!");
			
		}catch (InputMismatchException e) {
			System.out.println("Dado(s) invalidos!");
		}
		

		
	}

}
