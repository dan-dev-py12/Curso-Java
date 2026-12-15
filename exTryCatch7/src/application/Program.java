
package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import entities.Aluno;

public class Program {

    public static void main(String[] args) {

        List<Aluno> alunos = new ArrayList<>();

        try (Scanner sc = new Scanner(System.in)) {

            while (true) {

                try {

                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();

                    System.out.print("Nota 01: ");
                    double nota1 = Double.parseDouble(sc.nextLine());

                    System.out.print("Nota 02: ");
                    double nota2 = Double.parseDouble(sc.nextLine());

                    if (nota1 >= 0 && nota1 <= 10 &&
                        nota2 >= 0 && nota2 <= 10) {

                        Aluno aluno = new Aluno(nome, nota1, nota2);

                        alunos.add(aluno);

                        System.out.printf("Aluno %s cadastrado!%n",aluno.getNome());

                    } else {

                        System.out.println("Notas invalidas! Digite entre 0 e 10.");
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Dados invalidos!");
                    System.out.println("Tente novamente!");

                } finally {

                    System.out.println("Tentativa de cadastro finalizada.");
                }

                try {

                    System.out.println("\n1 - Cadastrar novo aluno.");
                    System.out.println("2 - Listar alunos.");
                    System.out.println("3 - Sair.");
                    System.out.print("Sua escolha: ");

                    int op = Integer.parseInt(sc.nextLine());

                    if (op == 1) {

                        continue;

                    } else if (op == 2) {

                        for (Aluno aluno : alunos) {

                            System.out.printf("Nome: %s%n", aluno.getNome());
                            System.out.printf("Nota 01: %.2f%n", aluno.getNota1());
                            System.out.printf("Nota 02: %.2f%n", aluno.getNota2());

                            double media = aluno.calcularMedia();

                            System.out.printf("Media: %.2f%n", media);
                            System.out.println("--------------------------");
                        }

                    } else if (op == 3) {

                        break;

                    } else {

                        System.out.println("Opcao inexistente!");
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Digite uma opcao numerica!");
                }
            }

        } finally {

            System.out.println("Programa finalizado!");
        }
    }
}
