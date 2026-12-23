package weapons;

public class Pergaminho {

	private String tipo;
	
	public Pergaminho(String tipo) {
		this.tipo = tipo;
	}
	
	public String getTipo() {
		return tipo;
	}
	
	public String toString() {
		return "Pergaminho: " + tipo;
	}
}
