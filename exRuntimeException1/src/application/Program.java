package application;

import entities.Pessoa;

public class Program {

	public static void main(String[] args) {

		Pessoa p1 = new Pessoa("Daniel",99);
		p1.setIdade(10);
		System.out.printf("Nome: %s%nIdade: %d%n",p1.getNome(),p1.getIdade());
		
		Pessoa p2 = new Pessoa("Vitor",9);
		System.out.printf("Nome: %s%nIdade: %d%n",p2.getNome(),p2.getIdade());
	}

}
