package exComposition4;

public class Proprietario {

	private String nome;
	private int idade;
	
	public Proprietario(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	public void exibirProprietario() {
		System.out.printf("Nome do dono: %s%n",nome);
		System.out.printf("Idade: %d%n",idade);
	}

	@Override
	public String toString() {
		return " Nome do dono: " + nome + " |  Idade: " + idade + "";
	}
	
	
	
}
