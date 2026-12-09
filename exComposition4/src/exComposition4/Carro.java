package exComposition4;

public class Carro {

	private String modelo;
	private Motor motor;
	private Proprietario proprietario;
	
	public Carro(String modelo, Motor motor, Proprietario proprietario) {
		this.modelo = modelo;
		this.motor = motor;
		this.proprietario = proprietario;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Motor getMotor() {
		return motor;
	}

	public Proprietario getProprietario() {
		return proprietario;
	}

	
	public void exibirCarro() {
		System.out.printf("Modelo do carro -> %s%n",modelo);
		System.out.printf("Motor do carro -> %s%n",motor);
		System.out.printf("Dono do carro -> %s%n",proprietario);
	}
	
	
	
}
