package entities;

public class Poduto {

	private String nome;
	private double preco;
	
	public Poduto(String nome, double preco) {
		this.nome = nome;
		setPreco(preco);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		if (preco <= 0) {
			throw new IllegalArgumentException("Preco invalido");
		}
		this.preco = preco;
	}
	
	
}
