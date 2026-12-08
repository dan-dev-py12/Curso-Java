package app;

public class Computador {

	private String modelo;
	private Processador processador;
	
	public Computador(String modelo, Processador processador) {
		this.modelo = modelo;
		this.processador = processador;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Processador getProcessador() {
		return processador;
	}

	public void setProcessador(Processador processador) {
		this.processador = processador;
	}
	
	
	public void infoPc() {
		System.out.println("Info do PC:");
		System.out.printf("Modelo: %s%n",modelo);
		System.out.printf("Processador: %s%n", processador );
		System.out.println("-----------------------------------");
	}
	
	
	
	
}
