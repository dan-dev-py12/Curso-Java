package application;

import entities.Empresa;
import entities.Funcionario;

public class Program {

    public static void main(String[] args) {

        Empresa empresa = new Empresa();

        try {
            Funcionario f1 = new Funcionario("Daniel", 10000, 1001);
            empresa.cadastrarFuncionario(f1);

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            Funcionario f2 = new Funcionario("Vitor", 11000, 1002);
            empresa.cadastrarFuncionario(f2);

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        empresa.listarFuncionarios();
    }
}