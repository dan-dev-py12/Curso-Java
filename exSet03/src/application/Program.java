package application;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> pessoas = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        String op;

        do {
            System.out.printf("[1] Listar%n[2] Adicionar%n[3] Remover%n[4] Sair%n");
            op = sc.nextLine().trim();

            switch (op) {
                case "1" -> {
                    System.out.println("Total: " + pessoas.size());
                    pessoas.forEach(System.out::println);
                }
                case "2" -> {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine().trim();
                    if (nome.isEmpty()) {
                        System.out.println("Nome vazio.");
                    } else if (!pessoas.add(nome)) {
                        System.out.println("Esse nome já está na lista.");
                    }
                }
                case "3" -> {
                    System.out.print("Nome a remover: ");
                    if (!pessoas.remove(sc.nextLine().trim())) {
                        System.out.println("Nome não encontrado.");
                    }
                }
                case "4" -> System.out.println("FIM do programa");
                default -> System.out.println("Opção inválida.");
            }
        } while (!op.equals("4"));

        sc.close();
    }
}