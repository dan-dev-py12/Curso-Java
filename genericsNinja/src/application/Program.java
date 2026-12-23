package application;

import weapons.*;


public class Program {

	public static void main(String[] args) {
		
		
		BolsaNinja<Object> bolsaNinja = new BolsaNinja<>();
		bolsaNinja.adicionarFerramenta(new Kunai("Kunai Explosiva"));
		bolsaNinja.adicionarFerramenta(new Shuriken(3));
		bolsaNinja.adicionarFerramenta(new Pergaminho("Invocacao do sapo"));
		
		System.out.println("Itens da nossa bolsa ninja: ");
		bolsaNinja.mostrarFerramentas();
		
	}

}
