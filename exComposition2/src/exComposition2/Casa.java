package exComposition2;

public class Casa {

	private String cor;
	private int quantidadeQuartos;
	private Endereco endereco;
	
	public Casa(String cor, int quatidadeQuartos, Endereco endereco) {
		this.cor = cor;
		this.quantidadeQuartos = quatidadeQuartos;
		this.endereco = endereco;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public int getQuatidadeQuartos() {
		return quantidadeQuartos;
	}

	public void setQuatidadeQuartos(int quatidadeQuartos) {
		this.quantidadeQuartos = quatidadeQuartos;
	}

	public Endereco getEndereco() {
		return endereco;
	}

	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}
	
	public void exibirCasa() {
		System.out.printf("Cor da casa: %s%n",cor);
		System.out.printf("Quantidade de quartos: %s%n",quantidadeQuartos);
		System.out.printf("Endereco: %s%n", endereco);
	}
	
	
	
	
}
