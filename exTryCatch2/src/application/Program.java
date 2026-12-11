package application;


import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		
		
		try(Scanner sc = new Scanner(System.in)){
			
			System.out.printf("Digite um numero(String): ");
			String texto = sc.next();
			int num  = Integer.parseInt(texto);
			System.out.printf("Numero Convertido(Int): %s%n",num);
			
			
			
		}catch(NumberFormatException e) {
			System.out.println("Nao foi possivel realizar a conversao");
		}
		finally {
			System.out.println("Programa Finalizado!");
		}

	}

}
