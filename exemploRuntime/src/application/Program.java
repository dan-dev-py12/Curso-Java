package application;

import entities.Pessoa;

public class Program {

    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa();

        pessoa.validarIdade(-5);

        System.out.println("Programa finalizado!");
    }
}