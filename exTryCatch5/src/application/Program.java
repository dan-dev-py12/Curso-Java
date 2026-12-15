
package application;

import java.time.LocalDate;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        int anoAtual = LocalDate.now().getYear();

        try (Scanner sc = new Scanner(System.in)) {

            while (true) {

                try {

                    System.out.print("Ano de nascimento: ");

                    int ano = Integer.parseInt(sc.nextLine());

                    if (ano > 0 && ano <= anoAtual) {

                        int idade = anoAtual - ano;

                        System.out.println("Idade = " + idade);

                    } else {

                        System.out.println("Digite um ano valido!");
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Digite um numero inteiro!");

                }  
                finally {

                    System.out.println("Calculo finalizado!");
                }

                System.out.print("Calcular outra idade? (SIM/NAO): ");

                String opcao = sc.nextLine();

                if (opcao.equalsIgnoreCase("NAO")) {
                    break;

                } 
                else if (!opcao.equalsIgnoreCase("SIM")) {

                    System.out.println("Opcao invalida!");
                }
            }

        }  
        finally {

            System.out.println("Programa encerrado!");
        }
    }
}
