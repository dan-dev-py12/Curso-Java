package application;

import java.util.ArrayList;
import java.util.List;
import java.util.InputMismatchException;
import java.util.Scanner;

import entities.Aluno;

public class Program {

	public static void main(String[] args) {
		
		List<Aluno> alunos = new ArrayList<>();

		try (Scanner sc = new Scanner(System.in)) {

		    String continuar = "s";

		    while (continuar.equalsIgnoreCase("s")) {

		        System.out.print("Nome: ");
		        String nome = sc.nextLine();

		        System.out.print("Nota: ");
		        double nota = Double.parseDouble(sc.nextLine());

		        if (nota >= 0 && nota <= 10) {

		            Aluno aluno = new Aluno(nome, nota);

		            alunos.add(aluno);

		            System.out.println("Aluno cadastrado!");

		        } else {
		            System.out.println("Nota inválida!");
		        }

		        System.out.print("Deseja cadastrar outro aluno? (s/n): ");
		        continuar = sc.nextLine();
		    }

		    for (Aluno aluno : alunos) {
		        System.out.println("Nome: " + aluno.getNome());
		        System.out.println("Nota: " + aluno.getNota());
		    }

		}catch (InputMismatchException e) {
			System.out.println("Tipo de dado(s) invalido"); 
		}
}}
