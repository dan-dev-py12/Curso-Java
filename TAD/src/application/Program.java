package application;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		TadNum numero = new TadNum();
		
		while (true) {
			System.out.println("======================================");
			System.out.println("          Estudos do TAD Numero");
			System.out.println("======================================");
			System.out.println("0 - encerrar");
			System.out.println("1 - ler valor");
			System.out.println("2 - atribuir valor");
			
			System.out.print("Qual sua escolha? ");
			
			int opc = sc.nextInt();
			
			if (opc == 0) {
				break;
			}else if (opc == 1) {
				System.out.println("\n\n" + numero.getValor() + "\n\n");
			}else if (opc == 2) {
				System.out.println("forneca o novo valor: ");
				float v = sc.nextFloat();
				numero.setValor(v);
			}
			
		}
		System.out.println("----FIM----");

	}

}
