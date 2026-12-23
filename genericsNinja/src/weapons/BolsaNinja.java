package weapons;

import java.util.ArrayList;
import java.util.List;

public class BolsaNinja<T> {
	
	public BolsaNinja() {
		this.ferramentas = new ArrayList<>();
	}
	
	//I o Array
	private List<T> ferramentas;
	
	//c f
	public void adicionarFerramenta(T ferramenta) {
		ferramentas.add(ferramenta);
	}
	
	//m f
	public void mostrarFerramentas() {
		for (T ferramenta : ferramentas) {
			System.out.println(ferramenta);
		}
	}
	
	
	
}
