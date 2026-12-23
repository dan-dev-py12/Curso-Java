package application;

import entities.Caixa;

public class Program {

	public static void main(String[] args) {

		Caixa<Object> caixa = new Caixa<>();
		caixa.adicionarConteudo("Daniel");
		caixa.adicionarConteudo(18);
		caixa.adicionarConteudo(120.78);
		
		System.out.println("Conteudo na caixa: ");
		caixa.mostraConteudo();
		
	}

}
