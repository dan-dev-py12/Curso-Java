
package application;

import java.util.Scanner;
import entities.ContaBancaria;

public class Program {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Nome do titular: ");
            String nome = sc.nextLine();

            System.out.print("Saldo inicial: ");
            double saldoInicial = Double.parseDouble(sc.nextLine());

            if (saldoInicial < 0) {
                System.out.println("Saldo inicial inválido!");
                return;
            }

            ContaBancaria conta = new ContaBancaria(nome, saldoInicial);

            int opcao;

            do {
                System.out.println("\n--- MENU BANCÁRIO ---");
                System.out.println("1 - Depositar");
                System.out.println("2 - Sacar");
                System.out.println("3 - Consultar saldo");
                System.out.println("0 - Sair");
                System.out.print("Escolha: ");

                opcao = Integer.parseInt(sc.nextLine());

                switch (opcao) {

                    case 1:
                        System.out.print("Valor do depósito: ");
                        double deposito = Double.parseDouble(sc.nextLine());
                        conta.depositar(deposito);
                        break;

                    case 2:
                        System.out.print("Valor do saque: ");
                        double saque = Double.parseDouble(sc.nextLine());
                        conta.sacar(saque);
                        break;

                    case 3:
                        conta.consultarSaldo();
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } while (opcao != 0);

        } catch (NumberFormatException e) {

            System.out.println("Digite apenas valores numéricos!");

        } finally {

            System.out.println("Programa encerrado!");
        }
    }
}
