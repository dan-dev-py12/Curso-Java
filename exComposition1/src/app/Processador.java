package app;

public class Processador {

	private String marca;
	private int velocidadeHz;
	

	
	public Processador(String marca, int velocidadeHz) {
		this.marca = marca;
		this.velocidadeHz = velocidadeHz;
	}
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public int getVelocidadeHz() {
		return velocidadeHz;
	}
	public void setVelocidadeHz(int velocidadeHz) {
		this.velocidadeHz = velocidadeHz;
	}
	
	
	public void info() {
		System.out.println("Info do Processador:");
		System.out.printf("Marca: %s%n",marca);
		System.out.printf("Velocidade em Hz: %s%n",velocidadeHz);
		System.out.println("-----------------------------------");
	}

	@Override
	public String toString() {
		return " Marca: " + marca  + ", Velocidade em Hz: " + velocidadeHz + "";
	}
	
	
}
