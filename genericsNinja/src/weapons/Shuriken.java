package weapons;

public class Shuriken {

	private int tamanho;
	
	public Shuriken(int tam) {
		this.tamanho = tam;
	}
	
	public int getTamanho() {
		return tamanho;
	}
	
	@Override
	public String toString() {
		return "Shuriken de tamanho: " + tamanho;
	}
}
