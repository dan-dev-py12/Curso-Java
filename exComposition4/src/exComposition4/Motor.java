package exComposition4;

public class Motor {

	private String tipo;
	private int potencia;
	
	
	
	public Motor(String tipo, int potencia) {
		this.tipo = tipo;
		this.potencia = potencia;
	}

	

	public String getTipo() {
		return tipo;
	}



	public void setTipo(String tipo) {
		this.tipo = tipo;
	}



	public int getPotencia() {
		return potencia;
	}



	public void setPotencia(int potencia) {
		this.potencia = potencia;
	}



	public void exibirMotor() {
		System.out.printf("Tipo do motor: %s%n",tipo);
		System.out.printf("Potência do motor: %d",potencia);
	}



	@Override
	public String toString() {
		return " Tipo do motor: " + tipo + " | Potência: " + potencia + "";
	}
	
	
	
	
}
