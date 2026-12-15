package application;

import java.util.Scanner;

import entities.*;

public class Program {

	public static void main(String[] args) {
		
		try(Scanner sc = new Scanner(System.in)){
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			
			System.out.print("Idade: ");
			int idade = Integer.parseInt(sc.nextLine());
			
			Pessoa pessoa = new Pessoa(nome,idade);
			pessoa.validarIdade(idade);
			
		}
		catch (IdadeInvalidaException e) {
			System.out.println(e.getMessage());
		}
		
		
		
	}

}
