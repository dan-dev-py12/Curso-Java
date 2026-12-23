package entities;

import java.util.ArrayList;
import java.util.List;

public class Caixa<T> {
	
	private List<T> conteudos;
	
	public Caixa() {
		this.conteudos = new ArrayList<>();
	}
	
	
	public void adicionarConteudo(T conteudo) {
		conteudos.add(conteudo);
	}
	
	public void mostraConteudo() {
		for(T conteudo : conteudos) {
			System.out.println("Conteudo: " + conteudo);
		}
	}
}
