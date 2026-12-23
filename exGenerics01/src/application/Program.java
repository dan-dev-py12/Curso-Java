package application;

import entities.Caixa;

public class Program {

	public static void main(String[] args) {

		Caixa<String> caixaNomes = new Caixa<>();
		caixaNomes.adicionarConteudo("Daniel");
		caixaNomes.adicionarConteudo("Vitor");

		Caixa<Integer> caixaIdades = new Caixa<>();
		caixaIdades.adicionarConteudo(18);
		caixaIdades.adicionarConteudo(22);
		
		Caixa<Double> caixaNotas = new Caixa<>();
		caixaNotas.adicionarConteudo(9.88);
		caixaNotas.adicionarConteudo(7.50);
		
		System.out.println("Conteudo na caixa: ");
		caixaNomes.mostraConteudo();
		caixaIdades.mostraConteudo();
		caixaNotas.mostraConteudo();
		
	}

}
