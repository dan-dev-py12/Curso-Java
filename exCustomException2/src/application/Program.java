package application;

import java.util.Scanner;

import entities.ContaBancaria;
import exceptions.SaldoInsuficienteException;

public class Program {

	public static void main(String[] args) {

		
		try(Scanner sc = new Scanner(System.in)){
			System.out.print("Numero da conta: ");
			int numeroConta = Integer.parseInt(sc.nextLine());
			
			System.out.print("Titular da conta: ");
			String titular = sc.nextLine();
			
			System.out.print("Saldo da conta: ");
			double saldo = Double.parseDouble(sc.nextLine());
			
			ContaBancaria conta = new ContaBancaria(numeroConta,titular,saldo);
			
			System.out.print("Valor para deposito: ");
			double deposito = Double.parseDouble(sc.nextLine());
			conta.depositar(deposito);
			
			System.out.print("Valor para saque: ");
			double saque = Double.parseDouble(sc.nextLine());
			conta.sacar(saque);
			
			System.out.println("Saldo atual: " + conta.getSaldo());
		}
		catch(SaldoInsuficienteException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
