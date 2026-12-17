package entities;

import java.util.ArrayList;
import exception.NotaInvalidaException;

public class Aluno {
	
	private String nome;
	private ArrayList<Double> notas;
	
	public Aluno(String nome) {
		this.nome = nome;
		this.notas = new ArrayList<>();
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public ArrayList<Double> getNotas() {
		return notas;
	}

	public void adicionarNota(double nota) throws NotaInvalidaException {
		if (nota >= 0 && nota <=10) {
			notas.add(nota);
		}
		else {
			throw new NotaInvalidaException("Nota invalidaa!!");
		}
	}
	
	public double calcularMedia(ArrayList<Double> notas) {
		double somaNotas = 0;
		for(int i=0;i<notas.size();i++) {
			somaNotas += notas.get(i);
		}
		double mediaNotas = somaNotas / notas.size();
		
		return mediaNotas;
		
	}
	
}
