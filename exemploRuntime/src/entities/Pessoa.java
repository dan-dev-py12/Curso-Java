package entities;

import exception.IdadeInvalidaException;

public class Pessoa {

    public void validarIdade(int idade) {

        if (idade < 0) {
            throw new IdadeInvalidaException("Idade inválida!");
        }

        System.out.println("Idade válida!");
    }
}